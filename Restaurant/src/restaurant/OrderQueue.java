package restaurant;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

public class OrderQueue {
    private final BlockingQueue<Order> queue = new LinkedBlockingQueue<>();

    // Yeni sifarişi növbəyə əlavə edir
    public void addOrder(Order order) throws InterruptedException {
        queue.put(order);
        System.out.println("🧾 Order added to queue: " + order.getDescription());
    }

    // Növbədən sifariş götürür
    public Order takeOrder() throws InterruptedException {
        return queue.take();
    }

    // Queue obyektini qaytarır
    public BlockingQueue<Order> getQueue() {
        return queue;
    }
}
