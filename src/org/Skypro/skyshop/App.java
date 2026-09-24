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
import java.util.List;
import java.util.Map;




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

        SearchEngine engine = new SearchEngine();
        engine.add(meat);
        engine.add(milk);
        engine.add(stew);
        engine.add(sugar);
        engine.add(coffee);
        engine.add(cookie);


        engine.add(ascent);
        engine.add(guarantee);
        engine.add(discount);


        java.util.Collection < Searchable> r1 =  engine.search("молоко");
        System.out.println(r1);

        java.util.Collection < Searchable> r2 =  engine.search("Скидки");
        System.out.println(r2);

        java.util.Collection <Searchable> r3 = engine.search("доставка");
        System.out.println(r3);

        java.util.Collection <Searchable> r4 = engine.search("Хлеб");
        System.out.println(r4);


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

            SearchEngine engine1 = new SearchEngine();
            Searchable product1 = new SimpleProduct("печенье печенье", 369);
            Searchable article1 = new Article("подьем", "подьем товара");
            engine.add(product1);
            engine.add(article1);
            try {
                Searchable best = engine.searchBestResult("подьем");
                System.out.println("лучший результат");
                System.out.println(best.getStringRepresentation());
            } catch (BestResultNotFound e1) {
                System.out.println(e.getMessage());
            }


            try {
                Searchable best1 = engine1.searchBestResult("дверь");
                System.out.println("найденный продукт" + best1);
            } catch (BestResultNotFound e1) {
                System.out.println(e.getMessage());
            }
        }
        SearchEngine engine2 = new SearchEngine();
        java.util.Collection <Searchable> results = engine.search("печенье");
        System.out.println(results);
        for (Searchable result : results) {
            System.out.println(result.getStringRepresentation());
        }

        List<Product> removeProducts = basket.removeByName("тушенка");
        System.out.println("удаленные продукты");
        for (Product product : removeProducts) {
            System.out.println(product);
        }
        System.out.println("корзина после удаления");
        basket.printBasketContent();

        List<Product> notRemoveProducts = basket.removeByName("говядина");
        if (notRemoveProducts.isEmpty()) {
            System.out.println("список пуст");
        }
        System.out.println("корзина после изменений");
        basket.printBasketContent();


        java.util.Collection <Searchable> results0 = engine.search("молоко");
        for (Searchable result : results) {
            System.out.println(result.getStringRepresentation());
            java.util.Collection <Searchable> result1 =  engine.search("печенье");
            result1.forEach(System.out::println);
            java.util.Collection <Searchable> result2 =  engine.search("подьем");
            result2.forEach(System.out::println);
            java.util.Collection <Searchable> result3 =  engine.search("доставка");
            result3.forEach(System.out::println);

            List<Product> removeProducts0 = basket.removeByName("кофе");
            if (removeProducts.isEmpty()) {
                System.out.println("список пуст");
            } else {
                for (Product product : removeProducts) {
                    System.out.println(product);
                }
            }
            basket.printBasketContent();
        }

        List<Product> notRemove = basket.removeByName("книга");
        if (notRemove.isEmpty()) {
            System.out.println("список пуст");
        }

        }
    }




















