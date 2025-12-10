package restaurant;

import java.util.concurrent.BlockingQueue;

public class ChefWorker implements Runnable {
    private final BlockingQueue<Order> orderQueue;
    private final String chefName;

    public ChefWorker(BlockingQueue<Order> orderQueue, String chefName) {
        this.orderQueue = orderQueue;
        this.chefName = chefName;
    }

    @Override
    public void run() {
        try {
            while (true) {
                // Növbədən növbəti sifarişi götür (bloklayır əgər boşdursa)
                Order order = orderQueue.take();
                System.out.println(chefName + " started cooking order #" + order.getId() +
                        " (" + order.getDescription() + ")");
                order.process();
                System.out.println(chefName + " finished order #" + order.getId());
            }
        } catch (InterruptedException e) {
            System.out.println("👨‍🍳 " + chefName + " is done for the day.");
            Thread.currentThread().interrupt();
        }
    }
}
