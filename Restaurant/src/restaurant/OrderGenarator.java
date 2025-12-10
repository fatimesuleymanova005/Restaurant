package restaurant;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.Random;
public class OrderGenarator implements Runnable {
    private final BlockingQueue<Order> orderQueue;
    private final AtomicInteger idGenerator = new AtomicInteger(1);
    private volatile boolean running = true;
    private final Random random = new Random();

    private static final String[] FOOD_ITEMS = {
            "Pizza", "Burger", "Pasta", "Salad", "Sushi", "Steak", "Taco", "Soup"
    };

    public OrderGenarator(BlockingQueue<Order> orderQueue) {
        this.orderQueue = orderQueue;
    }

    @Override
    public void run() {
        while (running) {
            try {
                // Random yemək seç
                String item = FOOD_ITEMS[random.nextInt(FOOD_ITEMS.length)];
                int id = idGenerator.getAndIncrement();

                Order order = new Order(id, item);
                orderQueue.put(order); // Növbəyə əlavə et

                System.out.println("🧾 New order added: " + order.getDescription() + " (ID: " + id + ")");

                // 1–3 saniyə arası fasilə
                Thread.sleep(1000 + random.nextInt(2000));
            } catch (InterruptedException e) {
                System.out.println("Order generator interrupted!");
                Thread.currentThread().interrupt();
            }
        }

        System.out.println("❌ Order generator stopped.");
    }

    public void stop() {
        running = false;
    }
}
