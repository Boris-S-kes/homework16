package org.Skypro.Skyshop.Search;
import java.util.Comparator;


public class SearchableComparator implements Comparator <Searchable> {

    @Override
    public int compare(Searchable s1, Searchable s2 ) {
        int lengthCompare = Integer.compare(s1.getName().length(), s2.getName().length());
        if (lengthCompare != 0) {
            return lengthCompare;
        }

        // Ваша логика сравнения, например:
        return s1.getName().compareTo(s2.getName());
    }

}
