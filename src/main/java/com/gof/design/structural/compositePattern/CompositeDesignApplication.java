package com.gof.design.structural.compositePattern;

import java.util.ArrayList;
import java.util.List;

public class CompositeDesignApplication {

    public static void main(String[] args) {
        System.out.println(example());
    }

    public static String example() {
        Box root = new Box();
        root.add(new Product(120));
        Box nested = new Box();
        nested.add(new Product(50));
        nested.add(new Product(80));
        root.add(nested);
        return "total=" + root.total();
    }

    private interface CartItem {
        int total();
    }

    private static final class Product implements CartItem {
        private final int price;

        private Product(int price) {
            this.price = price;
        }

        @Override
        public int total() {
            return price;
        }
    }

    private static final class Box implements CartItem {
        private final List<CartItem> items = new ArrayList<>();

        private void add(CartItem item) {
            items.add(item);
        }

        @Override
        public int total() {
            return items.stream().mapToInt(CartItem::total).sum();
        }
    }
}
