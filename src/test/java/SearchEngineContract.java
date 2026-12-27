import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;
import static org.junit.jupiter.api.Assumptions.assumeTrue;

import java.time.Duration;
import java.util.List;
import java.util.NoSuchElementException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/** The same tests run against every version of the engine. */
abstract class SearchEngineContract {

    private SearchEngine engine;

    abstract SearchEngine newEngine();

    /** Only the fast version has to pass the million-document tests. */
    abstract boolean isFast();

    @BeforeEach
    void setUp() {
        engine = newEngine();
    }

    private void addExampleDocuments() {
        engine.add("d1", "Java streams and Java records");
        engine.add("d2", "Records in Java 21");
        engine.add("d3", "Python streams");
    }

    @Test
    void emptyEngineFindsNothing() {
        assertEquals(List.of(), engine.search("java"));
    }

    @Test
    void ranksByScoreThenId() {
        addExampleDocuments();
        assertEquals(List.of("d1", "d2"), engine.search("java"));
        assertEquals(List.of("d1", "d2"), engine.search("java records"));
        assertEquals(List.of("d1", "d3"), engine.search("streams"));
    }

    @Test
    void requiresEveryQueryWord() {
        addExampleDocuments();
        assertEquals(List.of("d1"), engine.search("java streams"));
        assertEquals(List.of(), engine.search("java rust"));
    }

    @Test
    void ignoresCaseAndPunctuation() {
        addExampleDocuments();
        assertEquals(List.of("d1"), engine.search("JAVA, streams!"));
        engine.add("d4", "co-op;CO-OP");
        assertEquals(List.of("d4"), engine.search("Co Op"));
    }

    @Test
    void digitsAreWords() {
        addExampleDocuments();
        assertEquals(List.of("d2"), engine.search("21"));
    }

    @Test
    void repeatedQueryWordCountsOnce() {
        addExampleDocuments();
        assertEquals(engine.search("java"), engine.search("java java"));
    }

    @Test
    void scoreCountsEveryOccurrenceInTheDocument() {
        engine.add("a", "cat");
        engine.add("b", "cat cat cat");
        engine.add("c", "cat cat");
        assertEquals(List.of("b", "c", "a"), engine.search("cat"));
    }

    @Test
    void queryWithNoWordsFindsNothing() {
        addExampleDocuments();
        assertEquals(List.of(), engine.search(""));
        assertEquals(List.of(), engine.search("  ...  "));
    }

    @Test
    void documentWithNoWordsIsNeverFound() {
        engine.add("blank", " -- ");
        assertEquals(List.of(), engine.search("blank"));
    }

    @Test
    void removedDocumentIsNotFound() {
        addExampleDocuments();
        engine.remove("d1");
        assertEquals(List.of("d2"), engine.search("java"));
        assertEquals(List.of("d3"), engine.search("streams"));
    }

    @Test
    void removeUnknownIdFails() {
        addExampleDocuments();
        assertThrows(NoSuchElementException.class, () -> engine.remove("nope"));
        assertEquals(List.of("d1", "d2"), engine.search("java"));
    }

    @Test
    void removeTwiceFails() {
        addExampleDocuments();
        engine.remove("d1");
        assertThrows(NoSuchElementException.class, () -> engine.remove("d1"));
    }

    @Test
    void addDuplicateIdFailsAndChangesNothing() {
        addExampleDocuments();
        assertThrows(IllegalArgumentException.class, () -> engine.add("d2", "anything"));
        assertEquals(List.of(), engine.search("anything"));
        assertEquals(List.of("d1", "d2"), engine.search("java"));
    }

    @Test
    void idCanBeReusedAfterRemove() {
        addExampleDocuments();
        engine.remove("d1");
        engine.add("d1", "Kotlin");
        assertEquals(List.of("d1"), engine.search("kotlin"));
        assertEquals(List.of("d2"), engine.search("java"));
    }

    @Test
    void searchResultCannotChangeTheEngine() {
        addExampleDocuments();
        List<String> result = engine.search("java");
        try {
            result.clear();
        } catch (UnsupportedOperationException ignored) {
            // an unmodifiable list is fine too
        }
        assertEquals(List.of("d1", "d2"), engine.search("java"));
    }

    // ---- performance: FastOogle only ----

    private static final int MILLION = 1_000_000;

    private void addMillionDocuments() {
        for (int i = 0; i < MILLION; i++) {
            engine.add("doc" + i, "common " + i);
        }
        engine.add("needle", "a rare needle in the haystack");
    }

    @Test
    void rareWordIsFoundQuicklyAmongMillionDocuments() {
        assumeTrue(isFast());
        addMillionDocuments();
        assertTimeoutPreemptively(Duration.ofMillis(500), () -> {
            for (int i = 0; i < 1_000; i++) {
                assertEquals(List.of("needle"), engine.search("needle haystack"));
            }
        });
    }

    @Test
    void rareWordNextToCommonWordIsFoundQuickly() {
        assumeTrue(isFast());
        addMillionDocuments();
        engine.add("both", "common needle");
        assertTimeoutPreemptively(Duration.ofMillis(500), () -> {
            for (int i = 0; i < 1_000; i++) {
                assertEquals(List.of("both"), engine.search("common needle"));
            }
        });
    }

    @Test
    void removeIsQuickAmongMillionDocuments() {
        assumeTrue(isFast());
        addMillionDocuments();
        assertTimeoutPreemptively(Duration.ofMillis(500), () -> {
            for (int i = 0; i < 1_000; i++) {
                engine.remove("doc" + i);
            }
        });
        assertEquals(List.of(), engine.search("0"));
    }
}
