package org.Skypro.Skyshop.Search;

import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class SearchEngine {
    private final LinkedList <Searchable> items;

    public SearchEngine(){
        this.items = new LinkedList<>();
    }


    public void add(Searchable searchable) {
        items.add(searchable);
    }

    public Map < String,Searchable> search(String searchString) {
        Map< String,Searchable> results = new TreeMap<>();
        for (Searchable item : items) {
            if (item == null) {
                continue;
            }

            String searchTerm = item.getSearchTerm();
            if (searchTerm != null && searchTerm.contains(searchString)) {
                results.put(item.getName(),item);
            }
        }
        return results;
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










