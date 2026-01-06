import java.util.ArrayList;

// ADD ELEMENT TO ARRAYLIST EXAMPLE


public class Collections{
    public static void main(String[] args){
        ArrayList<String>list = new ArrayList<>();

        // Add elements
        list.add("Apple");
        list.add("Banana");
        list.add("Mango");
        list.add("Cherry");

        // remove element

        list.remove(1);
        
        // get element
        String fruit  = list.get(2);
        System.out.println("Fruit at index 2:" + fruit);

        System.out.println("Fruits in the list: " + list);
    }
}
