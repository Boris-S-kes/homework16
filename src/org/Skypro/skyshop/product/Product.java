package org.Skypro.Skyshop.product;


import org.Skypro.Skyshop.Search.Searchable;

public abstract class Product implements Searchable {
     private final String name;

    public Product(String name) {
        this.name = name;

    }

    public  String getName() {
        return name;
    }

    public abstract int getPrice();

    public abstract boolean isSpecial();

    @Override
    public abstract String toString();

@Override
public String getSearchTerm() {
    return getName();
}
@Override
    public String getContentType() {
    return "PRODUCT";
}
@Override
    public String getStringRepresentation() {
    return Searchable.super.getStringRepresentation();

}

}



