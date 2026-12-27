package com.practice.oogle;

import java.util.*;
import java.util.stream.Collectors;

public class OogleIndexed implements Oogle {

    private final HashMap<String, HashSet<Page>> pageIndex;
    private final HashSet<Page> pages;

    public OogleIndexed() {
        pages = new HashSet<>();
        pageIndex = new HashMap<>();
    }

    @Override
    public void add(Page page) {

        throwIfInvalidPage(page);

        indexPage(page);
    }

    @Override
    public Set<Page> find(String... words) {

        throwIfInvalidWords(words);
        Set<String> searchWords = Arrays.stream(words)
                .map(s -> s.toLowerCase(Locale.ROOT))
                .collect(Collectors.toSet());
        Set<Page> matchingPages = null;
        for(String word: searchWords) {
            Set<Page> pagesIndexedForWord = pageIndex.get(word);
            if(pagesIndexedForWord == null || pagesIndexedForWord.isEmpty()) {
                return Set.of();
            }
            if(matchingPages == null) {
                matchingPages = new HashSet<>(pagesIndexedForWord);
            }
            else {
                matchingPages.retainAll(pagesIndexedForWord);
            }

        }

        return matchingPages;
    }

    @Override
    public int size() {

        return pages.size();
    }

    private void indexPage(Page page) {

        Set<String> pageContent = Arrays.stream(
                        page.content().split("[ ,.]+"))
                .map(s -> s.toLowerCase(Locale.ROOT))
                .collect(Collectors.toSet());
        for(String word: pageContent) {
            pageIndex.computeIfAbsent(word, k -> new HashSet<>()).add(page);
        }

        pages.add(page);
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
