package shopsphere;
/**
 *
 * @author tayeb
 */
public class Product {
    
   private int id ;
   private String name;
   private double price;
   private int stockQuantity; 
    
    
  public Product(int id,String name,double price,int stockQuantity){
        this.id = id;
        this.name = name;
        this.price = price;
        this.stockQuantity = stockQuantity;
    }
    
    public int getId(){
        return id;
    }
    
    public String getName(){
        return name;
    }
    
    public double getPrice(){
        return price;
    }
    
    public int getStockQuantity(){
        return stockQuantity;
    }
    
   
   public void decreaseStock(int amount){
       
       if(amount > 0 && stockQuantity >=amount){
           stockQuantity -= amount;
           System.out.println("Successfully decresed stock");
       }else{
           System.out.println("not allowed: invalid amunt or insufficient stock");
       }
       
   }
   public void increaseStock(int amount){
           if(amount > 0){
                stockQuantity += amount; 
                System.out.println("Successfully increased stock");
               
           }else{
               System.out.println("Invalid amount");
           }
    }
    
}
