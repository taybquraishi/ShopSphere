package shopsphere;
import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;
/**
 *
 * @author tayeb
 */
public class ShopSphere {

    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        
         Inventory inventory = new Inventory();
         for (Product p : FileStorage.loadProducts()) {
           inventory.addProduct(p);
          }
         
         OrderService orderService = new OrderService(inventory);
         orderService.loadOrders(FileStorage.loadOrders());
        
         
        int choice = 0;
        
        while(choice != 8){
            System.out.println("===== ShopSphere Menu =====");
            System.out.println("1. Add Product");
            System.out.println("2. List Products");
            System.out.println("3. Increase Stock");
            System.out.println("4. Decrease Stock");
            System.out.println("5. Low Stock Alert");
            System.out.println("6. Place Order");
            System.out.println("7. View Order History");
            System.out.println("8. Exit");
            
            System.out.println("Enter Your Choice: ");
            choice = input.nextInt();
            
            switch(choice){
            
                case 1:{
                    System.out.println("Enter product ID: ");
                    int id = input.nextInt();
                    System.out.println("Enter product name: ");
                    String name = input.next();
                    System.out.println("Enter product price: ");
                    double price = input.nextDouble();
                    System.out.println("Enter stock Quintity: ");
                    int stockQuantity = input.nextInt();
                    
                    Product newProduct = new Product(id,name,price,stockQuantity);
                    inventory.addProduct(newProduct);
                    
                    break;
                }
                case 2:
                    System.out.println("========== Products ==========");

                    inventory.displayProducts();

                    System.out.println("==============================");
                    
                    break;
                
                case 3:{ 
                    System.out.println("Enter product ID: ");
                    int id = input.nextInt();
                    System.out.println("Enter amount to increase: ");
                    int amount = input.nextInt();
                    
                  Product found = inventory.findProductById(id);
       
                 if(found != null){
                     found.increaseStock(amount);
                     System.out.println("New stock: "
                             + found.getStockQuantity());
                  }else{
                    System.out.println("Product not found!");
                      }
                   break;
                }
                case 4:{
                    System.out.println("Enter product ID: ");
                    int id = input.nextInt();
                    System.out.println("Enter amount to decrease: ");
                    int amount = input.nextInt();
                    
                    Product found = inventory.findProductById(id);
                   
                    if(found != null){
                        found.decreaseStock(amount);
                        System.out.println("Remaining stock: "+ found.getStockQuantity());
                    }else{
                        System.out.println("product not found");
                    }
                    break;
                }
                
                case 5:{
                    System.out.println("Enter Stock threshold:");
                    int threshold = input.nextInt();
                    inventory.lowStockAlert(threshold);
                    break;
                }
                
                case 6:{
                    List<OrderItem> items = new ArrayList<>();

                    System.out.print("How many order items? ");
                    int count = input.nextInt();

               if (count <= 0) {
                  System.out.println("Invalid item count!");
                 break;
               }

              boolean valid = true;

             for (int i = 0; i < count; i++) {
             System.out.print("Enter product ID: ");
             int id = input.nextInt();

             System.out.print("Enter quantity: ");
             int quantity = input.nextInt();

             Product product = inventory.findProductById(id);

              if (product == null) {
                System.out.println("Product not found!");
                valid = false;
                break;
             }

             if (quantity <= 0) {
               System.out.println("Invalid quantity!");
               valid = false;
               break;
          }

              items.add(new OrderItem(
              id,
              quantity,
              product.getPrice()
             ));
           }

             if (valid) {
               orderService.placeOrder(items);
             } else {
               System.out.println("Order rejected!");
               }

             break;
        }
                
                case 7:{
                    orderService.viewOrderHistory();
                    break;
                }
                
                case 8: {
                  FileStorage.saveProducts(inventory.getProducts());
                 FileStorage.saveOrders(orderService.getOrders());
                  System.out.println("Exiting ShopSphere...");
                   break;
                }
                    
                default:
                    System.out.println("invalid choice!");
        }
            
            
        }

        
        
        
        
    }
    
}
