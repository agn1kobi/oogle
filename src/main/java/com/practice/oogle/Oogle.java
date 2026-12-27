package com.practice.oogle;

import java.util.Set;

public interface Oogle {



    void add(Page page);

    Set<Page> find(String... words);

    int size();
}
