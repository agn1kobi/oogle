package com.practice.oogle;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

class OoglePerformanceTest {

    @Test
    @Disabled("Enable when comparing implementations")
    void compareBasicAndIndexedSearchSpeed() {
        Oogle basic = new OogleBasic();
        Oogle indexed = new OogleIndexed();

        for (int i = 0; i < 2_000; i++) {
            Page page = new Page("https://site/" + i, "apple banana orange grape " + i);
            basic.add(page);
            indexed.add(page);
        }

        long basicNanos = timeSearches(basic);
        long indexedNanos = timeSearches(indexed);

        System.out.println("basic   : " + basicNanos + " ns");
        System.out.println("indexed : " + indexedNanos + " ns");

        assertTrue(indexedNanos <= basicNanos, "indexed implementation should not be slower");
    }

    private static long timeSearches(Oogle oogle) {
        long start = System.nanoTime();
        for (int i = 0; i < 1_000; i++) {
            oogle.find("apple", "banana");
            oogle.find("orange");
            oogle.find("grape", String.valueOf(i % 20));
        }
        return System.nanoTime() - start;
    }
}
