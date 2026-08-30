package org.Skypro.Skyshop.Search;

import org.Skypro.Skyshop.Search.Searchable;

public class Article implements Searchable {
    private final String title;
    private final String text;

    public Article(String title, String text) {
        this.title = title;
        this.text = text;
    }

    @Override
    public String toString() {
        return title + ":" + text;
    }

    @Override
    public String getSearchTerm() {
        return toString();
    }

    @Override
    public String getContentType() {
        return "Article";
    }

    @Override
    public String getName() {
        return title;
    }
}





