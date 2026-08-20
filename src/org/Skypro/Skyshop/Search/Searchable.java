package org.Skypro.Skyshop.Search;

public interface Searchable {
    String getSearchTerm();
    String getContentType();
    String getName();

    default String getStringRepresentation() {
        return getName()+ "тип"+ getContentType();
    }

}
