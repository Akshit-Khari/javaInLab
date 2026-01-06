import java.util.*;

// A generic class with type parameter T 

// class Box<T>{
//     private T value;
//     public void set(T value){
//         this.value = value;
//     }

//         public T get(){
//             return value;
//         }
//     }

// public class Generic{
//     public static void main(String[] args){
//         Box<Integer> intBox = new Box<>();
//         intBox.set(100);
//         System.out.println("Interger value :"+ intBox.get());

//         Box<String> strBox = new Box<>();

//         strBox.set("Java Programing:");
//         System.out.println("String value : " + strBox.get());

//     }
// }

public class Generic{

    // Generic Method 
    public static <T> void printArray(T[] array){
        for(T element : array){
            System.out.print(element + " ");
        }
        System.out.println();
    }

    public static void main(String[] args){
        Integer[] intArray = {1, 2, 3, 4, 5};
        String[] strArray = {"A", "B" , "C"};

        printArray(intArray);
        printArray(strArray);
        
    }
}