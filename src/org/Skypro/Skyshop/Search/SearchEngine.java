package org.Skypro.Skyshop.Search;

import java.util.HashSet;
import java.util.Set;
import java.util.TreeSet;


public class SearchEngine {
    private final Set <Searchable> items;

    public SearchEngine(){
        this.items = new HashSet<>();
    }


    public void add(Searchable searchable) {
        items.add(searchable);
    }

    public Set < Searchable> search(String searchString) {
        return items.stream()
                .filter(item -> item != null && item.getSearchTerm() != null && item.getSearchTerm().contains(searchString))
                .collect(java.util.stream.Collectors.toCollection(() -> new TreeSet<>(new SearchableComparator())));

    }

    public Searchable searchBestResult(String search) throws BestResultNotFound {
        if (search == null || search.isBlank());



        Searchable bestResult = null;
        int maxCount = 0;
        for (Searchable item : items) {
            if (item == null || item.getSearchTerm() == null) {
                continue;
            }
            String searchTermh = item.getSearchTerm();
            int count = 0;
            int index =0;
            int indexSubString = searchTermh.indexOf(search);
            while (indexSubString != -1) {
                count++;
                index = indexSubString + search.length();
                indexSubString = searchTermh.indexOf(search,index);
            }

            if (count > maxCount) {
                maxCount = count;
                bestResult = item;
            }
            if (bestResult == null) {
                throw new BestResultNotFound("по вашему запросу" + search + "ничего не найдено");
            }
        }
        return bestResult;
    }

















}










