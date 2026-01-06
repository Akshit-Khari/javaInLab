import java.util.*;

public class Set{
    public static void main(String[] args){
        // CREATING HashSet 

        HashSet<String> hash = new HashSet<>();

        hash.add("Banana");
        hash.add("Apple");
        hash.add("Mango");
        hash.add("Apple"); // duplicate ingored

        System.out.println("HashSet: " + hash);

        System.out.println("Contains Apple? "+ hash.contains("Apple"));

        // Remove element
        hash.remove("Mango");
        System.out.println("After removing Mango : "+ hash );
        
        // Print size 
        System.out.println("Size of HashSet :"+ hash.size());


        // CRETATING LinkedHashSet
        LinkedHashSet<String>Linkedhash = new LinkedHashSet<>();

        // Adding elements
        Linkedhash.add("Banana");
        Linkedhash.add("Apple");
        Linkedhash.add("Mango");
        Linkedhash.add("Apple"); // duplicate ingored

        System.out.println("LinkedHashSet: " + Linkedhash);

        // remove element
        Linkedhash.remove("Mango");
        System.out.println("After removing Mango : "+ Linkedhash );

        // check empty 
        System.out.println("Is LinkedHashSet empty? " + Linkedhash.isEmpty());


        // CREATING TreeSet

        TreeSet<String> tree = new TreeSet<>();

        // Adding elements
        tree.add("Banana");
        tree.add("Apple");
        tree.add("Mango");
        tree.add("Apple"); // duplicate ingored

        System.out.println("TreeSet :" + tree);

        // First element 
        System.out.println("first element :" + tree.first());

        // last element
        System.out.println("last element : " + tree.last());

        System.out.println(tree.headSet("Mango")); // elements before Mango

        System.out.println(tree.tailSet("Banana")); // elements from Banana

        System.out.println(tree.subSet("Apple" , "Mango"));

        System.out.println(tree.higher("Apple"));

        System.out.println(tree.lower("Mango"));

    }
}