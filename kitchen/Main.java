package kitchen.app;

import kitchen.model.Counter;
import kitchen.model.DaySales;
import kitchen.model.DineInCounter;
import kitchen.model.OnlineCounter;

public class Main {

    public static void main(String[] args) throws InterruptedException {
        DaySales sales = new DaySales();

        String[] dineItems = {"Pizza", "Soup", "Sushi", "Pasta"};
        String[] onlineItems = {"Soup", "Pasta", "Burger", "Pizza"};

        Counter[] counters = {
            new DineInCounter(dineItems, sales),
            new OnlineCounter(onlineItems, sales)
        };

        Thread t1 = new Thread(counters[0], counters[0].getName());
        Thread t2 = new Thread(counters[1], counters[1].getName());

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("---- Day summary ----");
        int totalRejected = 0;
        for (int i = 0; i < counters.length; i++) {
            Counter c = counters[i];
            System.out.println(c.getName() + ": " + c.getBills() + " bill(s), "
                    + c.getRejected() + " rejected, Rs. " + c.getAmount());
            totalRejected = totalRejected + c.getRejected();
        }
        System.out.println("Total bills: " + sales.getBillCount());
        System.out.println("Rejected: " + totalRejected);
        System.out.println("Day total: Rs. " + sales.getTotal());
    }
}
