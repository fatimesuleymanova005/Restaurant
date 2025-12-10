package restaurant;

public class Order {
    private final int id;
    private final String description;

    public Order(int id, String description) {
        this.id = id;
        this.description = description;
    }

    public int getId() {
        return id;
    }

    public String getDescription() {
        return description;
    }

    // Sifarişi "hazırlamaq" metodu
    public void process() {
        try {
            System.out.println("👨‍🍳 Processing order #" + id + " (" + description + ")...");
            // Bişirmə müddəti (1–4 saniyə arası random)
            Thread.sleep((int) (1000 + Math.random() * 3000));
            System.out.println("✅ Order #" + id + " (" + description + ") is ready!");
        } catch (InterruptedException e) {
            System.out.println("⚠️ Order #" + id + " was interrupted!");
            Thread.currentThread().interrupt();
        }
    }

    @Override
    public String toString() {
        return "Order{" +
                "id=" + id +
                ", description='" + description + '\'' +
                '}';
    }
}
