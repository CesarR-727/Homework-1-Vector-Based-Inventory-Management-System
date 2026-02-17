
- In Product class it stores 6 pieces of data and takes all 6 fields as parameters to intialize a product object. I added getters and setters to ech field.I also added some overriden methods like toString() to format the product neatly and method like hashCode and equals.
- In ProductInvetory class manages a collection of product objects using a Vector, using opertaions like adding,removing,finding and updating products.It also includes utility methods for filtering.
- In OrderItem class I stored items in order with a subtotal field.
- In Order class is used to manage orders like Id, customer name, date, and status along with a collection of ORderItem objects stored in a Vector. 
- The OrderManager class servers as a system for a collection of ORder objects stored in a Vector. It includes utility methods for retrieving orders,counting total orders and calculating  renvenue from orders and prints the summary of the order.
- In VectorUtils class provides generic, reusable static methods for common Vector operations, including swapping elements, finding the maximum, counting matches, filtering by condition, and computing the sum and average of numeric vectors. 
- In GenericContainer is uses wrapper around Vector<T> that provides operations such as adding, removing, retreiving and checking for items.
- In VectorComparisonDemo class shows Vector and ArrayList comparsion. It helps us understand the performance for each and lets us know which is better to use.
