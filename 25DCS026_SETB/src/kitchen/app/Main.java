package kitchen.app;

import kitchen.model.*;

public class Main {

    public static void main(String[] args) {

        DaySales sales = new DaySales();

        String[] dineItems = {"Pizza", "Soup", "Sushi", "Pasta"};
        String[] onlineItems = {"Soup", "Pasta", "Burger", "Pizza"};

        Counter[] counters = {
            new DineInCounter(dineItems, sales),
            new OnlineCounter(onlineItems, sales)
        };

        Thread[] threads = new Thread[2];

        for (int i = 0; i < counters.length; i++) {
            threads[i] = new Thread(counters[i], counters[i].getName());
            threads[i].start();
        }

        try {
            for (Thread t : threads) {
                t.join();
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return;
        }

        int rejected = 0;

        System.out.println("---- Day summary ----");

        for (Counter c : counters) {
            System.out.println(
                c.getName() + ": " + c.getBills() + " bill(s), "
                + c.getRejected() + " rejected, Rs. " + c.getAmount()
            );
            rejected += c.getRejected();
        }

        System.out.println("Total bills: " + sales.getBillCount());
        System.out.println("Rejected: " + rejected);
        System.out.println("Day total: Rs. " + sales.getTotal());
    }
}
