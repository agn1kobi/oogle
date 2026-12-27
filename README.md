# Oogle

A lightweight site search tool, similar to a search engine. Someone has decided to codename it **Oogle**.

## The task

Build two implementations of the search engine:

| Class | What it is |
|---|---|
| `OogleBasic` | Gets the project up and running. Probably uses some sort of linear sweep through the data. |
| `OogleIndexed` | A faster version delivered later, based on lessons learned from the first. Aim for **at least a ten-fold** speed-up. |

The interface (`Oogle`) and the unit tests are already written. All the tests pass once your algorithm is correct.

## Constraints

- **Hardware:** slow, but with enough memory to hold all the pages up to **four times over**.
  Think of a low-speed embedded device that can't install the latest frameworks.
- **Scale:** over **1,000 pages** and a very wide range of searches.
- **Threads:** single-threaded only.

## How Oogle behaves

**Adding pages**
- An external "web crawler" finds pages, captures their URL and content, and calls `Oogle.add` with a `Page`.
- A page's URL and content must not be blank.
- Content is words separated only by **spaces, commas and full stops**. You can ignore all other punctuation.

**Finding pages**
- `Oogle.find` returns every page that contains **all** the search words (an AND search).
- Searches are **not case-sensitive**.
- Searching for an empty or null word is not valid.

## Rules

You may change any file, but **do not**:
- remove any unit test scenarios (refactoring them is fine, as long as the test cases stay)
- change the `Oogle` interface
- bring in third-party libraries: core Java only

Above all, write **readable, production-quality code**. You can add methods, fields and classes as you see fit.
A solution should fit in a few dozen lines. No UI is needed: the unit tests demonstrate it works.

## Order of work

1. **`OogleBasic` first.** Implement `size()` first, then the rest. Keep it simple and focus on readability and getting
   all the tests to pass.
2. **Then `OogleIndexed`.** Some code can be copied from the basic version. That duplication is fine, but it may also be
   a chance to restructure.
3. **Compare speed** with `OoglePerformanceTest`. It prints how long 1,000 searches take on each version.
   - It is switched off by default: remove its `@Disabled` line to run it, and put it back if it slows you down.
   - It repeats the same few searches on a small number of pages. Your version should still hold up with many more
     pages and a wider variety of search terms.

## Tests

`OogleContractTest` holds the shared tests. `OogleBasicTest` and `OogleIndexedTest` each extend it and only supply the
implementation, so the same tests run against both classes.

Run the whole suite often, from IntelliJ or with:

```bash
mvn test
```

Feel free to add more tests or new test classes.
