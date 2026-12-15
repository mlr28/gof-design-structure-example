package com.gof.design.creational.singletonPattern;

public class SingletonDesignApplication {

    public static void main(String[] args) {
        System.out.println(example());
    }

    public static String example() {
        OrderIdGenerator a = OrderIdGenerator.getInstance();
        OrderIdGenerator b = OrderIdGenerator.getInstance();
        return "sameInstance=" + (a == b) + ",nextId=" + a.nextId();
    }

    private static final class OrderIdGenerator {
        private static volatile OrderIdGenerator instance;
        private int current = 1000;

        private OrderIdGenerator() {
        }

        static OrderIdGenerator getInstance() {
            if (instance == null) {
                synchronized (OrderIdGenerator.class) {
                    if (instance == null) {
                        instance = new OrderIdGenerator();
                    }
                }
            }
            return instance;
        }

        int nextId() {
            return ++current;
        }
    }
}
