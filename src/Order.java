
import java.util.Vector;

public class Order {
    
private String orderId;
private String customerName;
private String orderDate;
private Vector<OrderItem> items;
private String orderStatus;

public Order(String orderId, String customerName, String orderDate){
    this.orderId=orderId;
    this.customerName=customerName;
    this.orderDate=orderDate;
    this.orderStatus="Pending";
    this.items=new Vector<>();
}

//Getters
public String getOrderId() {
        return orderId;
    }

public String getCustomerName() {
        return customerName;
    }

public String getOrderDate() {
        return orderDate;
    }

public String getOrderStatus() {
        return orderStatus;
    }

 public Vector<OrderItem> getItems(){
    return new Vector<>(items);
 }
//Setters
public void setOrderId(String orderId) {
        this.orderId = orderId;
    }
    
    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }
    
    public void setOrderDate(String orderDate) {
        this.orderDate = orderDate;
    }


//Step 1
public void addItem(OrderItem item){

    if(item == null) {
        System.err.println("Error: Cannot add null item");
        return;
    }

    //check if itme with same productId already exists
    for(OrderItem existingItem: items){
        if(existingItem.getProductId().equals(item.getProductId())){
            System.err.println("Warning: Item with product Id "+ item.getProductId() + " already exist in order");
            return;
        }
    }

    items.add(item);
}


//Step 2
public boolean removeItem(String productId){
    if(productId == null ||productId.isEmpty()){
        return false;
    }
    
    for(int i=0; i<items.size(); i++){
        if(items.get(i).getProductId().equals(productId)){
            items.remove(i);
            return true;
        }
    }
    return false;
}

//Step 3
public OrderItem findItem(String productId){
    if(productId == null || productId.isEmpty()){
        return null;
    }
    
    for(OrderItem item: items){
        if(item.getProductId().equals(productId)){
            return item;
        }
    }
    return null;
}

//Stpe 4
public double calculateTotal() {
    double total=0;
    for(OrderItem item: items){
        total += item.getSubtotal();
    }
    return total;
}

//Step 5
public int getTotalItems() {
    int total=0;
    for(OrderItem item: items){
        total += item.getQuantity();
    }
    return total;

}

//Stpe 6 
public void updateStatus(String newStatus){
    if(newStatus == null || newStatus.isEmpty()){
        System.err.println("Error: Invalid status");
        return;
    }
    this.orderStatus=newStatus;
    System.err.println("Order "+ orderId + " status update to: "+ newStatus);
} 
//

//Step 7
public void printOrder(){
    System.out.println("\n" + "=".repeat(90));
        System.out.println("ORDER DETAILS");
        System.out.println("=".repeat(90));
        System.out.println("Order ID: " + orderId);
        System.out.println("Customer: " + customerName);
        System.out.println("Date: " + orderDate);
        System.out.println("Status: " + orderStatus);
        System.out.println("-".repeat(90));
        
        if (items.isEmpty()) {
            System.out.println("No items in this order");
        } else {
            System.out.printf("%-12s %-25s %10s %12s %12s%n", 
                "Product ID", "Product Name", "Quantity", "Unit Price", "Subtotal");
            System.out.println("-".repeat(90));
            
            for (OrderItem item : items) {
                System.out.printf("%-12s %-25s %10d $%11.2f $%11.2f%n",
                    item.getProductId(),
                    item.getProductName(),
                    item.getQuantity(),
                    item.getUnitPrice(),
                    item.getSubtotal());
            }
        }
        
        System.out.println("-".repeat(90));
        System.out.println("Total Items: " + getTotalItems());
        System.out.printf("Order Total: $%.2f%n", calculateTotal());
        System.out.println("=".repeat(90) + "\n");
    }

    @Override
    public String toString() {
        return String.format("Order[ID=%s, Customer=%s, Date=%s, Status=%s, Items=%d, Total=$%.2f]",
            orderId, customerName, orderDate, orderStatus, items.size(), calculateTotal());
    }

}
