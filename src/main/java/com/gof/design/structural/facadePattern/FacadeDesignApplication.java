package com.gof.design.structural.facadePattern;

public class FacadeDesignApplication {

    public static void main(String[] args) {
        System.out.println(example());
    }

    public static String example() {
        return new OrderFacade().place("OK-CHAIR", "ACC-42", 299);
    }

    private static final class Inventory {
        boolean available(String sku) {
            return sku.startsWith("OK-");
        }
    }

    private static final class Payments {
        String charge(String account, int amount) {
            return "charged " + amount + " to " + account;
        }
    }

    private static final class Shipping {
        String label(String sku) {
            return "label:" + sku;
        }
    }

    private static final class OrderFacade {
        private final Inventory inventory = new Inventory();
        private final Payments payments = new Payments();
        private final Shipping shipping = new Shipping();

        private String place(String sku, String account, int amount) {
            if (!inventory.available(sku)) {
                return "rejected:not-available";
            }
            return payments.charge(account, amount) + "," + shipping.label(sku);
        }
    }
}
