
import java.util.Enumeration;
import java.util.Vector;

public class ProductInventory {
    
private Vector<Product> products;

public ProductInventory(){
    this.products=new Vector<>();
}
//Step 1
public void addProduct(Product product){
    if(product == null) {
        return;
    }
    for(Product p : products){
        if(p.getProductId().equals(product.getProductId())){
            System.err.println("Error: Product ID "+ product.getProductId()+ " already exists.");
            return;
        }
    }
    products.add(product);
}
//Step 2
public boolean removeProduct(String productId){
    Product product = findProduct(productId);
    if(product != null){
        return products.remove(product);
    }
return false;
}
//Step 3
public Product findProduct(String productId){
    for(Product p : products){
        if(p.getProductId().equals(productId)){
            return p;
        }
    }
    return null;
}
//Step 4
public Vector<Product> getProductsByCategory(String category) {
    Vector<Product> filtered= new Vector<>();
    for(Product p: products){
        if(p.getCategory().equalsIgnoreCase(category) ){
            filtered.add(p);
        }
    }
    return filtered;
}
//Step 5
public Vector<Product> getLowStockProducts(int threshold){
    Vector<Product> lowStock= new Vector<>();
    for(Product p: products){
        if(p.getQuantityInStock()< threshold){
            lowStock.add(p);
        }
    }
    return lowStock;
}
//Step 6
public double getTotalInventoryValue() {
    double total=0;
    for(Product p : products) {
        total += p.getPrice() * p.getQuantityInStock();
    }
    return total;
}
//Step 7
public void updateStock(String productId, int quantityChange){
    Product product = findProduct(productId);
    if(product != null ){
        int newQuantity =product.getQuantityInStock()+ quantityChange;
        if(newQuantity<0){
            System.err.println("Error: Stock cannot go negative.");
            return;
        }
        product.setQuantityInStock(newQuantity);
    } else {
        System.err.println("Error: Product"+ productId+ " not found.");
    }
}
//Step 8 Chnage this maybe 
public void printAllProducts(){
if (products.isEmpty()) {
            System.out.println("Inventory is empty.");
            return;
        }

        System.out.printf("%-6s %-15s %-15s %-11s %-10s %-15s\n",
                "ID", "Name", "Category", "Price", "Qty", "Supplier");
        System.out.println("-------------------------------------------------------------------");

        for (Product p : products) {
            System.out.println(p);
        }
}

//Step 9
public int getTotalProducts(){
return products.size();
}
//Step 10
public void printCapacityInfo(){
System.err.println("Current Size: "+products.size());
System.err.println("Vector Capacity: "+products.capacity());
}


//Task 3.1
public void optimizeCapacity() {
    products.trimToSize();
    System.err.println("Vector capacity is optimized to match the current size");
}

public void ensureCapacity(int minCapacity){
    if(minCapacity <= 0){
        System.err.println("Minimum capacity must be greater than 0.");
        return;
    }
    products.ensureCapacity(minCapacity);
    System.err.println("Capacity is ensured to at least:" + minCapacity);
}

public void printCapacityReport() {

    int size = products.size();
    int capacity = products.capacity();

    double utilization = capacity == 0 ? 0 :
            ((double) size / capacity) * 100;

    int remainingSpace = capacity - size;

    System.out.println("\n===== VECTOR CAPACITY REPORT =====");
    System.out.println("Current Size: " + size);
    System.out.println("Current Capacity: " + capacity);
    System.out.printf("Capacity Utilization: %.2f%%\n", utilization);
    System.out.println("Remaining Before Resize: " + remainingSpace);
    System.out.println("==================================\n");
}

//Task 3.2
// Enumeration is a legacy interface that was introduced early on in Java and later replaced by Iterator interface.It can only work with legacy classes such
// as Vector and HashTables.You should only use legacy when dealing with legacy code that uses Vector and HashTable.
// You should use Iterator mostly becuase it is more modern and it is more flexible and has more functionally.



public void printProductsUsingEnumeration(){
    if(products.isEmpty()){
        System.err.println("Inventory is empty.");
        return;
    }

    Enumeration<Product> enumeration=products.elements();

    System.err.println("Printing using Enumeration:");
    while(enumeration.hasMoreElements()){
        System.err.println(enumeration.nextElement());
    }
}






}
