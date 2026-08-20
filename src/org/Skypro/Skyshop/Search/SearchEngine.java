package org.Skypro.Skyshop.Search;

public class SearchEngine {
    public final Searchable[] searchableItems;

    public SearchEngine(int size) {
        this.searchableItems = new Searchable[size];
    }

    public void add(Searchable searchable) {
        for (int i = 0; i < searchableItems.length; i++) {
            if (searchableItems[i] == null) {
                searchableItems[i] = searchable;
                return;
            }
        }
    }

    public Searchable[] search(String searchString) {
        Searchable[] results = new Searchable[5];
        int foundCount = 0;
        for (Searchable item : searchableItems) {
            if (item == null) {
                continue;
            }
            String term = item.getSearchTerm();
            if (term != null && term.contains(searchString)) {
                results[foundCount] = item;
                foundCount++;

                if (foundCount == 5) {
                    break;
                }
            }
        }
        return results;
    }
}











