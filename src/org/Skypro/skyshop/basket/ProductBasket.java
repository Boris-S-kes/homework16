package org.Skypro.Skyshop.basket;


import org.Skypro.Skyshop.product.Product;

import java.util.List;
import java.util.Map;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Collection;
import java.util.function.Predicate;


public class  ProductBasket {
    private final Map<String, List<Product>> products;

    public ProductBasket() {
        products = new HashMap<>();
    }


    public void addProducts(Product product) {
        products.computeIfAbsent(product.getName(), k -> new ArrayList<>()).add(product);

    }

    public List<Product> removeByName(String name) {
        List<Product> removeProducts = products.remove(name);

        if (removeProducts == null) {
            return new ArrayList<>();
        }

        return removeProducts;
    }

    public int getTotalPrice() {
        return products.values().stream()
                .flatMap(Collection::stream)
                .mapToInt(Product::getPrice)
                .sum();

    }

    public void printBasketContent() {
        if (products.isEmpty()) {
            System.out.println("В корзине пусто");
            return;
        }

        products.values().stream()
                .flatMap(Collection::stream)
                .forEach(System.out::println);




        System.out.println("сумма корзины:" + getTotalPrice());

    }

    public boolean isProductBasketName(String name) {
        return products.containsKey(name);

    }

    public int getProductCount() {
        return products.values().stream()
                .mapToInt(List::size)
                .sum();
    }
public long getSpecialCount(Predicate<Product> special) {
 return products.values().stream()
         .flatMap(Collection::stream)
         .filter(special)
         .count();
}


    public void clear() {
        products.clear();
    }
}

























