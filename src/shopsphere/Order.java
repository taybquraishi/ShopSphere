package shopsphere;
import java.util.List;
import java.util.ArrayList;
/**
 *
 * @author tayeb
 */
public class Order {

    private int orderId;
    
    private List<OrderItem> items = new ArrayList<>();
    
    private OrderStatus status;
    
public enum OrderStatus{
    PENDING,
    COMPLETED,
    CANCELLED
}

public Order(int orderId){
    
    this.orderId = orderId;
    this.status = OrderStatus.PENDING;
}

public void addItem(OrderItem item){
   this.items.add(item);
}

public int getOrderId(){
    return orderId;
}

public List<OrderItem> getItems(){
    return items;
}

public OrderStatus getStatus(){
    return status;
}

public void setStatus(OrderStatus status) {
    this.status = status;
}

    
}
