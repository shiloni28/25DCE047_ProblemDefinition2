package kitchen.app;

import kitchen.model.Counter;
import kitchen.model.DaySales;
import kitchen.model.DineInCounter;
import kitchen.model.OnlineCounter;

public class Main {
    public static void main(String[] args) {
        DaySales daySales = new DaySales();
        Counter[] counters = {
            new DineInCounter(
                    new String[]{"Pizza", "Soup", "Sushi", "Pasta"}, daySales),
            new OnlineCounter(
                    new String[]{"Soup", "Pasta", "Burger", "Pizza"}, daySales)
        };
        Thread[] threads = new Thread[counters.length];
        for (int i = 0; i < counters.length; i++) {
            threads[i] = new Thread(counters[i], counters[i].getName());
            threads[i].start();
        }
        for (Thread thread : threads) {
            try {
                thread.join();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.out.println("Main thread was interrupted.");
                return;
            }
        }
        int totalRejected = 0;
        System.out.println("DAY SUMMARY");
        for (Counter counter : counters) {
            System.out.println(counter.getName() + ": " + counter.getBills() + " bill, " + counter.getRejected() + " rejected, Rs. " + counter.getAmount());
            totalRejected += counter.getRejected();
        }
        System.out.println("TOTAL BILLS: " + daySales.getBillCount());
        System.out.println("REJECTED: " + totalRejected);
        System.out.println("DAY TOTAL: Rs. " + daySales.getTotal());
    }
}
