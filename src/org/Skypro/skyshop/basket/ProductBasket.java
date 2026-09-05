package org.Skypro.Skyshop.basket;


import org.Skypro.Skyshop.product.Product;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

public class ProductBasket {
    private final LinkedList <Product> products;

    public ProductBasket () {
        this.products = new LinkedList<>();
    }


    public void addProducts(Product product) {
        products.add(product);
    }
    public List<Product> removeByName(String name) {
        List<Product> removeProducts = new LinkedList<>();
        Iterator<Product>iterator = products.iterator();
        while (iterator.hasNext()) {
            Product product = iterator.next();
            if (product.getName().equals(name)) {
                removeProducts.add(product);
                iterator.remove();
            }
        }
            return removeProducts;
        }

        public int getTotalPrice() {
        int totalPrice = 0;
        for (Product product : products) {
            totalPrice += product.getPrice();
            }

        return totalPrice;
    }

    public void printBasketContent() {
        if (products.isEmpty()) {
            System.out.println("В корзине пусто");
            return;
        }
        for (Product product : products) {
            System.out.println(product);
        }
        System.out.println("сумма корзины:" + getTotalPrice());

    }

    public boolean isProductBasketName(String name) {
        for (Product product : products) {
            if (product != null && product.getName().equals(name)) {
                return true;
            }
        }
        return false;
    }
    public int getProductCount() {
        return products.size();
    }
    public void clear() {
       products.clear();
        }
    }























