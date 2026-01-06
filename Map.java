import java.util.*;

public class Map {
    public static void main(String[] args){
        // hashMap creation

        HashMap<Integer, String> hash = new HashMap<>();

        // Adding elements
        hash.put(1, "Apple");
        hash.put(2, "Banana");
        hash.put(3, "Cherry");
        hash.put(2, "Blurberry");

        System.out.println("Initial hashmap");

        // Access element using get()

        System.out.println("value for ley 2:" + hash.get(2));

        // check if key or value exists
        System.out.println("Contains key 3?" + hash.containsKey(3));
        System.out.println("Contains value Apple?" + hash.containsValue("Apple"));

        // update value for a key 
        hash.put(3, "Date"); // replaces Cherry with Date
        System.out.println("Updated hashmap: "+ hash);

        // remove a key-value pair
        hash.remove(1);
        System.out.println("After removing key 1:"+ hash);

        // get all key 

        System.out.println("keys : " + hash.keySet());

        // get all values
        System.out.println("Value : " + hash.values());

        // get all key - value pairs
        System.out.println("Entries : "+ hash.entrySet());

        // Iterate through the map using for-each 
        for(Map.Entry<Integer, String> entry : hash.entrySet()){
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
    }
}
