import java.io.*;
import java.util.*;

public class Arrraylist{
    public static void main(String[] args){
        ArrayList<Integer>nums = new ArrayList<>();

        // Add elements with the help of for loop
        for(int i=1;i<=5; i++){
            nums.add(i);

            // print the elements
            System.out.println("Numbers in list:" + nums);

            // size of ArrayList
            System.out.println("Size of ArrayList:" + nums.size());

            // remove index element 3

            nums.remove(3);
            System.out.println("Numbers in list after removing index 3:" + nums);

            // printing element element 1 by 
            for(int x = 0;x<nums.size();x++){
                System.out.println("Element at index " + nums.get(x));
            }

        }
    }
}
