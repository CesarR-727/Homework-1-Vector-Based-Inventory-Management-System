
import java.util.Vector;

public class VectorUtils {
    
    
//Method 1: Generic Swap
public static <T> void swap(Vector<T> vec, int index1, int index2){
  if(vec == null){
    throw new IllegalArgumentException("Vector cannnot be null");
  }  
  if(index1 <0 || index1 >= vec.size() || index2 <0 || index2 >= vec.size()){
    throw new IndexOutOfBoundsException("Invalid Index");
  }

  T temp=vec.get(index1);
  vec.set(index1, vec.get(index2));
  vec.set(index2, temp);
}

//Method 2: Generic Find Maximum
public static <T extends Comparable<T>> T findMax(Vector<T> vec){
    if(vec == null || vec.isEmpty()){
        throw new IllegalArgumentException("Vector cannot be null or empty");
    }

    T max=vec.get(0);
    for (int i = 1; i< vec.size(); i++) {
        if(vec.get(i).compareTo(max) >0){
            max=vec.get(i);
        }
    }
    return max;
}

//Method 3: Generic Count
public static <T> int countMatches(Vector<T> vec, T target){
    if(vec == null){
        return 0;
    }
    int count=0;
    for(T item: vec){
        if(item == null && target == null){
            count++;
        } else if (item != null && item.equals(target)){
            count++;
        }
    }
    return count;
}

//Method 4: Generic Filter
public static <t> Vector<T> filter(Vector<T>vec, Predicate<T> condition){
    Vector<T> result = new Vector<>();

    if(vec == null || condition == null ){
        return result;
    }
    for(T item: vec){
        if(condition.test(item)){
            result.add(item);
        }
    }
    return result;
}

//Method 5: Sum Numbers
public static <T extends Number> double sumNumbers(Vector<T> numbers){
    if(numbers == null || numbers.isEmpty()){
        return 0;
    }
    double sum=0;
    for(T number : numbers){
        sum +=number.doubleValue();
    }
    return sum;
}

//Method 6: Average Numbers
public static <T extends Number> double averageNumbers(Vector<T> numbers){
    if(numbers == null || numbers.isEmpty()){
        return 0;
    }
    return sumNumbers(numbers) / numbers.size();
}



}
