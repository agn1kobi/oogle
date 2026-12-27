# Exercise 5: Oogle, a search engine in two versions

⏱️ 10 min reading · 50 min coding · 10 min review

## The engine

Oogle stores text documents and finds the ones that match a query.
You build it **twice**, behind the same interface:

1. **`BasicOogle`**: the simplest correct version. Searching may look at every document.
2. **`FastOogle`**: the same behaviour, built to stay fast when it holds a million documents.

Both versions must pass the same tests. Get `BasicOogle` working first, then build `FastOogle`.

## Words

- A document's text and a query are both split into **words**.
- A word is a run of letters or digits (`Character.isLetterOrDigit`). Everything else separates words.
- Matching ignores case: `"Java"`, `"JAVA"` and `"java"` are the same word.

## Operations

- `add(id, text)`: store a document. Fails if a document with that id is already stored.
- `remove(id)`: delete a document. Fails if no document has that id.
- `search(query)`: return the ids of the documents that contain **every** word of the query.
  - Order them by **score**, highest first. A document's score is the number of times the query's words appear in it.
    A word that appears twice in the query still counts once.
  - Break ties by id, in alphabetical order.
  - A query with no words returns an empty list.

## API

The tests in `src/test/java` call the engine exactly like this. Make them compile, then make them pass.

```java
public interface SearchEngine {
    void add(String id, String text);         // IllegalArgumentException if the id is already stored
    void remove(String id);                   // NoSuchElementException if no document has this id
    List<String> search(String query);        // ids, best match first
}

public class BasicOogle implements SearchEngine { public BasicOogle() ... }
public class FastOogle  implements SearchEngine { public FastOogle()  ... }
```

- Put everything in the default package (no `package` line), next to the tests.
- A failed call changes nothing.
- **Performance (`FastOogle` only):**
  - `search` must not look at every document. Its cost may depend on how many documents contain the query's words,
    but not on how many documents are stored.
  - `add` and `remove` may cost as much as the document's length, but no more.
  - Some tests store a million documents and will time out if this isn't true. `BasicOogle` skips those tests.

## Example

```
1.  add("d1", "Java streams and Java records")
2.  add("d2", "Records in Java 21")
3.  add("d3", "Python streams")

4.  search("java")              → [d1, d2]       (d1 scores 2, d2 scores 1)
5.  search("java records")      → [d1, d2]       (d1: 2+1 = 3, d2: 1+1 = 2)
6.  search("streams")           → [d1, d3]       (both score 1, so by id)
7.  search("JAVA, streams!")    → [d1]           (only d1 has both words)
8.  search("java java")         → [d1, d2]       (same as step 4)
9.  search("rust")              → []
10. search("  ...  ")           → []             (no words)

11. remove("d1")
12. search("java")              → [d2]
13. remove("d1")                → fails, d1 is not stored
14. add("d2", "anything")       → fails, d2 is already stored
15. add("d1", "Kotlin")                          (an id can be reused after remove)
16. search("kotlin")            → [d1]
```

## Rules for you

- Java 17 or 21, plain project, no frameworks.
- Internet allowed (docs, Baeldung), no AI.
- Readable code first. Tests are a bonus.
- Write down any questions you'd ask the interviewer. Asking them is part of the exercise.
- Think about what the two versions can share, and what they shouldn't.

## How to run it

1. Open this folder in IntelliJ (File → Open), it's a Maven project.
2. 10 min reading, then 50 min coding.
3. Don't open the chat until the timer rings, except to ask the interviewer a question.
4. Then paste the code (or say "done") for the 10-minute review.
