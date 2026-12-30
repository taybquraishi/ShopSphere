package shopsphere;
import java.util.List;
import java.util.ArrayList;
/**
 *
 * @author tayeb
 */

public class Inventory {
  
    private List<Product> products = new ArrayList<>();
    public List<Product> getProducts() {
    return products;
      }
    public void addProduct(Product product) {

    products.add(product);

    System.out.println("Product added successfully!");
}
    
    public void displayProducts(){
        
        for(Product p : products ){
            System.out.println(p.getId());
            System.out.println(p.getName());
            System.out.println(p.getPrice());
            System.out.println(p.getStockQuantity());
        }
        
    }
    
   public Product findProductById(int id){
       for(Product p : products ){
           if(p.getId() == id ){
               return p;
           }
       }
         return null;
   }
   
   
   public void removeProductById(int id){
       Product found = findProductById(id);
       if(found != null){
            products.remove(found);
            System.out.println("Product removed succesfully");
       
       }else{
           System.out.println("Product not found!");
       }
   }
   
   
   public void lowStockAlert(int threshold){
       boolean found = false;
       for(Product p : products){
           if(p.getStockQuantity() < threshold){
               System.out.println(p.getName() + " | Stock: " + p.getStockQuantity());

               found = true;
           }
       }
       if(!found){
           System.out.println("No low-stock products found!");
       }
   }


   
    
    
    
    
}
