import java.util.Objects;

public class Product {
    private String productId;
    private String name;
    private String category;
    private double price;
    private int quantityInStock;
    private String supplier;

    //Constructors takes all parameters
    public Product(String productId, String name,String category,double price, int quantityInStock, String supplier){
        this.productId=productId;
        this.name=name;
        this.category=category;
        this.price=price;
        this.quantityInStock=quantityInStock;
        this.supplier=supplier;
    }
    //Getters
    public String getProductId() {
        return productId;
    }
    public String getName() {
        return name;
    }
    public String getCategory(){
        return category;
    }
    public double getPrice(){
        return price;
    }
    public int getQuantityInStock(){
        return quantityInStock;
    }
    public String getSupplier() {
        return supplier;
    }
    //Setters
    public void setProductId(String produtId){
        this.productId=produtId;
    }
    public void setName(String name){
        this.name=name;
    }
    public void setCategory(String category){
        this.category=category;
    }
    public void setPrice(double price){
        this.price=price;
    }
    public void setQuantityInStock(int quantityInStock){
        this.quantityInStock=quantityInStock;
    }
    public void setSupplier(String supplier){
        this.supplier=supplier;
    }

    @Override
    public String toString() {              
        return String.format("%-6s %-15s %-15s $%-10.2f %-10d %-15s",
                productId, name, category, price, quantityInStock, supplier);
    } 

    
    @Override
    public boolean equals(Object obj){
        if(this == obj){
            return true;
        }
        if(obj == null || getClass() != obj.getClass() ){
            return false;
        }
        Product product=(Product) obj;
        return Objects.equals(productId,product.productId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(productId);
    }
    












}
