
import java.util.Vector;

public class OrderManager {
    
private Vector<Order> orders;

public OrderManager(){
    this.orders=new Vector<>();
}

//Step 1
public void addOrder( Order order){
    if(order == null){
        System.err.println("Error: Cannot and null order");
        return;
    }
    
    //Checks if there is any duplicate in orderID
    for(Order o: orders){
        if(o.getOrderId().equals(order.getOrderId())){
            System.err.println("Error: Order with Id "+ order.getOrderId() + " already exists");
            return;
        }
    }
    orders.add(order);
    System.err.println("Order added successfully: "+ order.getOrderId());
}

//Step 2
public Order findOrder(String orderId){
    for(Order order: orders){
        if(order.getOrderId().equals(orderId)){
            return order;
        }
    }
    return null;
}


//Step 3
public Vector<Order> getOrdersByStatus(String status){
    Vector<Order> result = new Vector<>();
    
    if(status == null || status.isEmpty()){
        return result;
    }
    
    for(Order order: orders){
        if(order.getOrderStatus().equalsIgnoreCase(status)){
            result.add(order);
        }
    }
    return result;
}

//Step 4
public Vector<Order> getOrdersByCustomer(String customerName){
    Vector<Order> result = new Vector<>();
    
    if(customerName == null || customerName.isEmpty()){
        return result;
    }
    
    for(Order order: orders){
        if(order.getCustomerName().equalsIgnoreCase(customerName)){
            result.add(order);
        }
    }
    return result;
}

//Step 5
public double getTotalRevenue(){
    double totalRevenue=0;
    for(Order order: orders){
        if(order.getOrderStatus().equalsIgnoreCase("Delivered")){
         totalRevenue += order.calculateTotal();   
        }     
    }

    return totalRevenue;
}

//Step 6
public void cancelOrder(String orderId){
    Order order= findOrder(orderId);
    if(order != null){
        order.updateStatus("Cancelled");
    }else{
        System.err.println("Error: Order not found: "+orderId);
    }
}

//Step 7
public void printAllOrders(){
    if (orders.isEmpty()) {
            System.out.println("No orders in the system");
            return;
        }
        
        System.out.println("\n" + "=".repeat(90));
        System.out.println("ALL ORDERS");
        System.out.println("=".repeat(90));
        
        for (Order order: orders){
            order.printOrder();
        }
        
        System.out.println("Total Orders: " + orders.size());
        System.out.println("=".repeat(90) + "\n");
}

//Step 8
public Vector<Order> getPendingOrders(){
    return getOrdersByStatus("Pending");
}

//Step 9
public int getOrderCount(){
    return orders.size();
}






}
