package shopsphere;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author tayeb
 */
public class FileStorage {
  

    private static final String PRODUCT_FILE = "products.txt";
    private static final String ORDER_FILE = "orders.txt";

    public static void saveProducts(List<Product> products) {

        try (BufferedWriter writer =
                new BufferedWriter(new FileWriter(PRODUCT_FILE))) {

            for (Product p : products) {
                writer.write(
                    p.getId() + "," +
                    p.getName() + "," +
                    p.getPrice() + "," +
                    p.getStockQuantity()
                );
                writer.newLine();
            }

            System.out.println("Products saved successfully!");

        } catch (IOException e) {
            System.out.println("Error saving products: " + e.getMessage());
        }
    }

    public static List<Product> loadProducts() {

        List<Product> products = new ArrayList<>();

        try (BufferedReader reader =
                new BufferedReader(new FileReader(PRODUCT_FILE))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split(",", -1);

                if (data.length != 4) {
                    throw new IllegalArgumentException("Invalid product line");
                }

                int id = Integer.parseInt(data[0]);
                String name = data[1];
                double price = Double.parseDouble(data[2]);
                int stock = Integer.parseInt(data[3]);

                if (id <= 0 || name.trim().isEmpty()
                        || !Double.isFinite(price)
                        || price < 0 || stock < 0) {
                    throw new IllegalArgumentException("Invalid product data");
                }

                for (Product existing : products) {
                    if (existing.getId() == id) {
                        throw new IllegalArgumentException("Duplicate ID");
                    }
                }

                products.add(new Product(id, name, price, stock));
            }

        } catch (FileNotFoundException e) {
            System.out.println("No product file found. Starting empty.");
            products.clear();

        } catch (IOException | IllegalArgumentException e) {
            System.out.println("Cannot load products. Starting empty.");
            products.clear();
        }

        return products;
    }

    public static void saveOrders(List<Order> orders) {

        try (BufferedWriter writer =
                new BufferedWriter(new FileWriter(ORDER_FILE))) {

            for (Order order : orders) {

                writer.write(
                    "ORDER," +
                    order.getOrderId() + "," +
                    order.getStatus().name()
                );
                writer.newLine();

                for (OrderItem item : order.getItems()) {
                    writer.write(
                        "ITEM," +
                        item.getProductId() + "," +
                        item.getQuantity() + "," +
                        item.getPriceAtPurchase()
                    );
                    writer.newLine();
                }

                writer.write("END");
                writer.newLine();
            }

            System.out.println("Orders saved successfully!");

        } catch (IOException e) {
            System.out.println("Error saving orders: " + e.getMessage());
        }
    }

    public static List<Order> loadOrders() {

        List<Order> orders = new ArrayList<>();

        try (BufferedReader reader =
                new BufferedReader(new FileReader(ORDER_FILE))) {

            String line;
            Order current = null;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split(",", -1);

                if (data[0].equals("ORDER")) {

                    if (current != null || data.length != 3) {
                        throw new IllegalArgumentException("Invalid order");
                    }

                    int id = Integer.parseInt(data[1]);

                    if (id <= 0) {
                        throw new IllegalArgumentException("Invalid order ID");
                    }

                    for (Order existing : orders) {
                        if (existing.getOrderId() == id) {
                            throw new IllegalArgumentException("Duplicate order");
                        }
                    }

                    current = new Order(id);
                    current.setStatus(
                        Order.OrderStatus.valueOf(data[2])
                    );

                } else if (data[0].equals("ITEM")) {

                    if (current == null || data.length != 4) {
                        throw new IllegalArgumentException("Invalid item");
                    }

                    int productId = Integer.parseInt(data[1]);
                    int quantity = Integer.parseInt(data[2]);
                    double price = Double.parseDouble(data[3]);

                    if (productId <= 0 || quantity <= 0 ||
                        !Double.isFinite(price) || price < 0) {
                        throw new IllegalArgumentException("Invalid item data");
                    }

                    current.addItem(
                        new OrderItem(productId, quantity, price)
                    );

                } else if (line.equals("END")) {

                    if (current == null || current.getItems().isEmpty()) {
                        throw new IllegalArgumentException("Invalid order end");
                    }

                    orders.add(current);
                    current = null;

                } else {
                    throw new IllegalArgumentException("Unknown record");
                }
            }

            if (current != null) {
                throw new IllegalArgumentException("Incomplete order");
            }

        } catch (FileNotFoundException e) {
            System.out.println("No order file found. Starting empty.");
            orders.clear();

        } catch (IOException | IllegalArgumentException e) {
            System.out.println("Cannot load orders. Starting empty.");
            orders.clear();
        }

        return orders;
    }
}

