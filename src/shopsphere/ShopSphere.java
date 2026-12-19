package shopsphere;
import java.util.Scanner;
/**
 *
 * @author tayeb
 */
public class ShopSphere {

    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        
         Inventory inventory = new Inventory();
        
         
        int choice = 0;
        
        while(choice != 6){
            System.out.println("===== ShopSphere Menu =====");
            System.out.println("1. Add Product");
            System.out.println("2. List Products");
            System.out.println("3. Increase Stock");
            System.out.println("4. Decrease Stock");
            System.out.println("5. Low Stock Alert");
            System.out.println("6. Exit");
            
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
                
                case 5:
                    System.out.println("Enter Stock threshold:");
                    int threshold = input.nextInt();
                    inventory.lowStockAlert(threshold);
                    break;
                
                case 6:
                    System.out.println("Exiting Shopsphere...");
                    break;
                    
                default:
                    System.out.println("invalid choice!");
        }
            
            
        }

        
        
        
        
    }
    
}
