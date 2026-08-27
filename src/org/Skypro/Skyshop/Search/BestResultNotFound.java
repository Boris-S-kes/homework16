package org.Skypro.Skyshop.Search;




public class BestResultNotFound extends Exception {
    public BestResultNotFound (String search) {
        super("по запросу " + search + " ничего не найдено");

    }

}
