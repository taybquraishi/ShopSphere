package shopsphere;
import java.util.List;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;


/**
 *
 * @author tayeb
 */
public class OrderService {

    private Inventory inventory;
    private List<Order> orders = new ArrayList<>();
    private int nextOrderId = 1;

    public OrderService(Inventory inventory){
        this.inventory = inventory;
    }
  
    
    public List<Order> getOrders() {
    return orders;
     }
    
    public void loadOrders(List<Order> savedOrders) {

    orders.clear();
    orders.addAll(savedOrders);

    nextOrderId = 1;

    for (Order order : orders) {
        if (order.getOrderId() >= nextOrderId) {
            nextOrderId = order.getOrderId() + 1;
        }
    }
}
     public void placeOrder(List<OrderItem> items) {

    if (items == null || items.isEmpty()) {
        System.out.println("Order cannot be empty!");
        return;
    }

    Map<Integer, Integer> required = new HashMap<>();

    // Step 1: Check all items
    for (OrderItem item : items) {

        if (item == null || item.getQuantity() <= 0) {
            System.out.println("Invalid order item!");
            return;
        }

        Product product =
                inventory.findProductById(item.getProductId());

        if (product == null) {
            System.out.println("Product not found: "
                    + item.getProductId());
            return;
        }

        if (Double.compare(item.getPriceAtPurchase(),
                product.getPrice()) != 0) {
            System.out.println("Price mismatch for product ID: "
                    + item.getProductId());
            return;
        }

        int total;

        try {
            total = Math.addExact(
                required.getOrDefault(item.getProductId(), 0),
                item.getQuantity()
            );
        } catch (ArithmeticException e) {
            System.out.println("Invalid total quantity!");
            return;
        }

        required.put(item.getProductId(), total);

        if (product.getStockQuantity() < total) {
            System.out.println("Insufficient stock for: "
                    + product.getName());
            System.out.println("Order rejected!");
            return;
        }
    }

    // Step 2: Reduce stock only after all checks pass
    for (Map.Entry<Integer, Integer> entry : required.entrySet()) {

        Product product =
                inventory.findProductById(entry.getKey());

        product.decreaseStock(entry.getValue());
    }

    // Step 3: Create the order
    Order order = new Order(nextOrderId++);

    for (OrderItem item : items) {
        order.addItem(item);
    }

    orders.add(order);

    System.out.println("Order placed successfully!");
    System.out.println("Order ID: " + order.getOrderId());
    System.out.println("Status: " + order.getStatus());
}
     
     public void viewOrderHistory() {

    if (orders.isEmpty()) {
        System.out.println("No orders found!");
        return;
    }

    for (Order order : orders) {

        System.out.println("========== Order ==========");
        System.out.println("Order ID: " + order.getOrderId());
        System.out.println("Status: " + order.getStatus());

        for (OrderItem item : order.getItems()) {
            System.out.println("Product ID: " + item.getProductId());
            System.out.println("Quantity: " + item.getQuantity());
            System.out.println("Price: " + item.getPriceAtPurchase());
        }

        System.out.println("===========================");
    }
}
     
    
    
       
}
