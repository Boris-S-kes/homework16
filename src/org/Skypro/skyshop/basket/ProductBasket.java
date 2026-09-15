package org.Skypro.Skyshop.basket;


import org.Skypro.Skyshop.product.Product;

import java.util.List;
import java.util.Map;
import java.util.ArrayList;
import java.util.HashMap;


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
        int totalPrice = 0;
        for (List<Product> productList : products.values()) {
            for (Product product : productList) {
                totalPrice += product.getPrice();
            }
        }

        return totalPrice;
    }

    public void printBasketContent() {
        if (products.isEmpty()) {
            System.out.println("В корзине пусто");
            return;
        }
        for (List<Product> productList : products.values()) {
            for (Product product : productList) {
                System.out.println(product);
            }
        }
        System.out.println("сумма корзины:" + getTotalPrice());

    }

    public boolean isProductBasketName(String name) {
        return products.containsKey(name);

    }

    public int getProductCount() {
        int count = 0;
        for (List<Product> productList : products.values()) {
            count += productList.size();
        }
        return count;
    }


    public void clear() {
        products.clear();
    }
}

























