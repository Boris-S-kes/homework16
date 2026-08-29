package org.Skypro.Skyshop;



import org.Skypro.Skyshop.Search.BestResultNotFound;
import org.Skypro.Skyshop.Search.SearchEngine;
import org.Skypro.Skyshop.Search.Article;
import org.Skypro.Skyshop.Search.Searchable;
import org.Skypro.Skyshop.product.Product;
import org.Skypro.Skyshop.basket.ProductBasket;
import org.Skypro.Skyshop.product.SimpleProduct;
import org.Skypro.Skyshop.product.FixPriceProduct;
import org.Skypro.Skyshop.product.DiscountedProduct;

import java.util.Arrays;


public class App {
    public static void main(String[] args) {
        ProductBasket basket = new ProductBasket();
        Product milk = new SimpleProduct("молоко", 50);
        Product coffee = new DiscountedProduct("кофе", 350, 11);
        Product meat = new FixPriceProduct("мясо с фиксированной ценой");
        Product cookie = new SimpleProduct("печенье", 369);
        Product sugar = new DiscountedProduct("Сахар", 55, 20);
        Product stew = new DiscountedProduct("тушенка", 180, 30);


        basket.addProducts(sugar);


        basket.addProducts(meat);
        basket.addProducts(milk);
        basket.addProducts(coffee);
        basket.addProducts(cookie);
        basket.addProducts(stew);

        basket.printBasketContent();

        System.out.println("сумма корзины:" + basket.getTotalPrice());
        System.out.println("есть в продаже печенье?" + basket.isProductBasketName("печенье"));
        System.out.println(" есть в продаже кофе ?" + basket.isProductBasketName("кофе"));
        basket.clear();
        basket.printBasketContent();

        Article ascent = new Article("подьем", "ежедневно");
        Article guarantee = new Article("гарантия", "12 месяцев");
        Article discount = new Article("скидка", "с красным ценником");

        SearchEngine engine = new SearchEngine(15);
        engine.add(meat);
        engine.add(milk);
        engine.add(stew);
        engine.add(sugar);
        engine.add(coffee);
        engine.add(cookie);


        engine.add(ascent);
        engine.add(guarantee);
        engine.add(discount);

        Searchable[] s1 = engine.search("скидка");
        System.out.println(Arrays.toString(s1));
        Searchable[] s2 = engine.search("кофе");
        System.out.println(Arrays.toString(s2));
        Searchable[] s3 = engine.search("Сахар");
        System.out.println(Arrays.toString(s3));
        Searchable[] s4 = engine.search("тушенка");
        System.out.println(Arrays.toString(s4));

        try {
            new SimpleProduct("печенье", 0);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
        try {
            new DiscountedProduct("кофе", 0, 0);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
        try {
            new FixPriceProduct("  ");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
        try {
            new DiscountedProduct("тушенка", 180, 110);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
        SearchEngine engine1 = new SearchEngine(10);
        Searchable product1 = new SimpleProduct("печенье печенье", 369);
        Searchable article1 = new Article("подьем", "подьем товара");
        engine.add(product1);
        engine.add(article1);
        try {
            Searchable best = engine.searchBestResult("подьем");
            System.out.println("лучший результат");
            System.out.println(best.getStringRepresentation());
        } catch (BestResultNotFound e) {
            System.out.println(e.getMessage());
        }

        try {
            Searchable best1 = engine1.searchBestResult("дверь");
            System.out.println("найденный продукт" + best1);
        } catch (BestResultNotFound e) {
            System.out.println(e.getMessage());
        }
    }
}









