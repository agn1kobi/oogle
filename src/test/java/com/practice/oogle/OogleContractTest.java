package com.practice.oogle;

import org.junit.jupiter.api.Test;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

abstract class OogleContractTest {

    protected abstract Oogle createOogle();

    @Test
    void sizeStartsAtZero() {
        Oogle oogle = createOogle();
        assertEquals(0, oogle.size());
    }

    @Test
    void addIncreasesSize() {
        Oogle oogle = createOogle();
        oogle.add(new Page("https://a.example", "apple orange"));
        oogle.add(new Page("https://b.example", "banana grape"));
        assertEquals(2, oogle.size());
    }

    @Test
    void findIsCaseInsensitiveAndAndBased() {
        Oogle oogle = createOogle();
        Page first = new Page("https://a.example", "Apple orange banana.");
        Page second = new Page("https://b.example", "orange, banana");
        Page third = new Page("https://c.example", "apple only");
        oogle.add(first);
        oogle.add(second);
        oogle.add(third);

        Set<Page> result = oogle.find("APPLE", "banana");

        assertEquals(Set.of(first), result);
    }

    @Test
    void findReturnsEmptyWhenNoMatches() {
        Oogle oogle = createOogle();
        oogle.add(new Page("https://a.example", "alpha beta gamma"));

        assertTrue(oogle.find("delta").isEmpty());
    }

    @Test
    void addRejectsInvalidPage() {
        Oogle oogle = createOogle();
        assertThrows(IllegalArgumentException.class, () -> oogle.add(null));
        assertThrows(IllegalArgumentException.class, () -> oogle.add(new Page("", "hello")));
        assertThrows(IllegalArgumentException.class, () -> oogle.add(new Page("https://a.example", "")));
    }

    @Test
    void findRejectsInvalidSearchWords() {
        Oogle oogle = createOogle();
        assertThrows(IllegalArgumentException.class, () -> oogle.find((String[]) null));
        assertThrows(IllegalArgumentException.class, oogle::find);
        assertThrows(IllegalArgumentException.class, () -> oogle.find(""));
        assertThrows(IllegalArgumentException.class, () -> oogle.find("hello", " "));
    }
}
