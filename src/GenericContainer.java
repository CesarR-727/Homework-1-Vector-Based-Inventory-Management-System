import java.util.Vector;

public class GenericContainer<T> {
    private Vector<T> items;

    public GenericContainer() {
        items = new Vector<>();
    }

    // Adds item
    public void add(T item) {
        items.add(item);
    }

    // Gets item 
    public T get(int index) {
        return items.get(index);
    }

    // Removes item
    public boolean remove(T item) {
        return items.remove(item);
    }

    // Returns size
    public int size() {
        return items.size();
    }

    // Returns copy of all items
    public Vector<T> getAll() {
        return new Vector<>(items);  // Return a copy (not original reference)
    }

    // Clears container
    public void clear() {
        items.clear();
    }

    // Checks if contains item
    public boolean contains(T item) {
        return items.contains(item);
    }

    // Adds all from another Vector
    public void addAll(Vector<T> other) {
        items.addAll(other);
    }

    @Override
    public String toString() {
        return items.toString();
    }
}
