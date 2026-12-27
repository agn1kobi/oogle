package com.practice.oogle;

import java.util.Objects;

public final class Page {
    private final String url;
    private final String content;

    public Page(String url, String content) {
        this.url = url;
        this.content = content;
    }

    public String url() {
        return url;
    }

    public String content() {
        return content;
    }

    public boolean hasBlankUrl() {
        return url == null || url.isBlank();
    }

    public boolean hasBlankContent() {
        return content == null || content.isBlank();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Page page)) {
            return false;
        }
        return Objects.equals(url, page.url) && Objects.equals(content, page.content);
    }

    @Override
    public int hashCode() {
        return Objects.hash(url, content);
    }

    @Override
    public String toString() {
        return "Page{" +
                "url='" + url + '\'' +
                ", content='" + content + '\'' +
                '}';
    }
}
