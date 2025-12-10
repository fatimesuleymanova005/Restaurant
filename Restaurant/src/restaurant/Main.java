package restaurant;

import java.util.concurrent.*;

public class Main {
    public static void main(String[] args) {
        // Order növbəsi (thread-safe)
        BlockingQueue<Order> orderQueue = new LinkedBlockingQueue<>();

        // Sifariş yaradan generator (müştərilər kimi)
        OrderGenarator generator = new OrderGenarator(orderQueue);
        Thread generatorThread = new Thread(generator);
        generatorThread.start();

        // 3 nəfərlik aşpaz komandası (ExecutorService)
        ExecutorService chefs = Executors.newFixedThreadPool(3);

        for (int i = 1; i <= 3; i++) {
            chefs.submit(new ChefWorker(orderQueue, "Chef-" + i));
        }

        // Sistem bir müddət işləsin (məs: 20 saniyə), sonra dayansın
        try {
            Thread.sleep(20000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Generator dayandırılsın
        generator.stop();
        chefs.shutdownNow();
        System.out.println("🍽️ Restaurant closed for the day!");
    }
}
