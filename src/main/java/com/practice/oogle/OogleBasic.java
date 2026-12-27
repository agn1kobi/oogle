package com.practice.oogle;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;
import java.util.stream.Collectors;

public class OogleBasic implements Oogle {

    private final Set<Page> pages;

    public OogleBasic() {
        pages = new HashSet<>();
    }

    @Override
    public void add(Page page) {

        throwIfInvalidPage(page);

        pages.add(page);
    }

    @Override
    public Set<Page> find(String... words) {

        throwIfInvalidWords(words);
        Set<String> searchWords = Arrays.stream(words)
                .map(s -> s.toLowerCase(Locale.ROOT))
                .collect(Collectors.toSet());
        Set<Page> matchingPages = new HashSet<>();
        for (Page page : pages) {
            Set<String> pageContent = Arrays.stream(
                    page.content().split("[ ,.]+"))
                    .map(s -> s.toLowerCase(Locale.ROOT))
                    .collect(Collectors.toSet());

            if (pageContent.containsAll(searchWords)) {
                matchingPages.add(page);
            }
        }

        return matchingPages;
    }

    @Override
    public int size() {

        return pages.size();
    }

    private void throwIfInvalidWords(String... words) {

        if (words == null || words.length == 0) {

            throw new IllegalArgumentException("Invalid search words");
        }

        for (String word : words) {
            if (word == null || word.trim().isEmpty()) {

                throw new IllegalArgumentException("Invalid search words");
            }
        }
    }

    private void throwIfInvalidPage(Page page) {

        if (page == null || page.hasBlankUrl() || page.hasBlankContent()) {

            throw new IllegalArgumentException("Invalid page");
        }
    }
}
