import java.util.*;

class Product {
    private int id;
    private String name;
    private double price;


    public Product(int id, String name, double price){
        this.id=id;
        this.name=name;
        this.price=price;
    }

    @Override
    public String toString(){
        return String.format("Product[%d: %s - $%.2f]", id, name, price);
    }

}


public class VectorComparisonDemo {
    
private static final int ProductAdd=10000;
private static final int RandomAccesses=1000;

public static void main(String[] args) {
    System.err.println("Vector and ArrayList Comparison");

    //Creates both collections and perfoms operations
    demonstrateOperations();

    System.err.println("Performance Tests");

    long vectorAddTime= measureAdd(new Vector<>());
    long arrayListAddTime=measureAdd(new ArrayList<>());

    long vectorAccessTime= measureAccess(new Vector<>());
    long arrayListAccessTime=measureAccess(new ArrayList<>());

    long vectorMemory= measureMemory(new Vector<>());
    long arrayListMemory=measureMemory(new ArrayList<>());


    printReport(vectorAddTime, arrayListAddTime,
                   vectorAccessTime, arrayListAccessTime,
                   vectorMemory, arrayListMemory);

}


private static void demonstrateOperations() {
    Vector<Product> vector=new Vector<>();
    ArrayList<Product> arrayList= new ArrayList<>();

    //Adds same products 
    Product p1= new Product(1, "Laptop", 999.99);
    Product p2= new Product(2, "Mouse", 19.99);
    Product p3= new Product(3, "Keyboard", 59.99);

    vector.add(p1);
    vector.add(p2);
    vector.add(p3);

    arrayList.add(p1);
    arrayList.add(p2);
    arrayList.add(p3);

    System.err.println("After adding 3 products:");
    System.err.println(" Vector Size: "+ vector.get(1));
    System.err.println("ArrayList Size: "+ arrayList.get(1));

    vector.remove(1);
    arrayList.remove(1);

    System.err.println("After removing index 1: ");
    System.err.println(" Vector Size: "+ vector.size());
    System.err.println("ArrayList Size: "+arrayList.size());

}

private static long measureAdd(List<Product> list){

    long start =System.nanoTime();
    for(int i=0; i< ProductAdd; i++){
        list.add(new Product(i, "Product"+i, Math.random()*1000));
    }
    return System.nanoTime()-start;
}

private static long measureAccess(List<Product> list){

    for(int i=0; i<ProductAdd; i++){
        list.add(new Product(i, "Product" +i, Math.random()*1000));
    }

    Random random=new Random(42);
    long start =System.nanoTime();
    for(int i=0; i< RandomAccesses; i++){
        list.get(random.nextInt(ProductAdd));
    }
    return System.nanoTime()-start;
}

private static long measureMemory(List<Product> list){

    Runtime runtime=Runtime.getRuntime();
    runtime.gc();

    long before=runtime.totalMemory() - runtime.freeMemory();
    for(int i=0; i< ProductAdd; i++){
        list.add(new Product(i, "Product"+i, 100.0));
    }
    runtime.gc();
    long after=runtime.totalMemory()-runtime.freeMemory();

    return after- before;


}

private static void printReport(long vAdd, long aAdd,long vAccess, long aAccess,long vMem, long aMem){

System.err.println("Test 1: Adding "+ ProductAdd+ " products");
printComparsion("Add", vAdd, aAdd);

System.err.println("Test 2: Accessing "+ RandomAccesses+ " random elements");
printComparsion("Access", vAccess, aAccess);

System.err.println("Test 3: Memory usage");
System.out.printf("  Vector:    %.2f MB\n", vMem / 1024.0 / 1024.0);
System.out.printf("  ArrayList: %.2f MB\n", aMem / 1024.0 / 1024.0);


}



private static void printComparsion(String operation, long vectorTime, long arrayListTime){
    double vMs= vectorTime/1_000_000.0;
    double aMs =arrayListTime/1_000_000.0;

     System.out.printf("  Vector:    %.2f ms\n", vMs);
    System.out.printf("  ArrayList: %.2f ms\n", aMs);


    String faster = aMs < vMs ? "ArrayList" : "Vector";
        double speedup = Math.max(vMs, aMs) / Math.min(vMs, aMs);
        System.out.printf("  → %s is %.1fx faster\n", faster, speedup);
}
}

//Performance diiference obsvered is that Vector is much slower than arrayList.
//I would choose vector over ArrayList when dealing with threads because it is thread-safe on vector
//I would choose Arraylist over vector anytime because it is overall better 