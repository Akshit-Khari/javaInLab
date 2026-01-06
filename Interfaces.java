import java.io.*;
import java.util.*;

// interface Interface1 {
//     final int a = 10;  // by default: public static final

//     void display();    // by default: public abstract
// }

// class TestClass implements Interface1 {
//     public void display() {
//         System.out.println("This is an example of interface");
//     }
// }

// public class Interfaces {
//     public static void main(String[] args) {
//         TestClass obj = new TestClass();
//         obj.display();
//         System.out.println(obj.a);  // or obj.a
//     }
// }


// 	Multiple Interfaces Example

interface Flyable{
    void fly();

}

interface Swimmable{
    void swim();


}

class Duck implements Flyable, Swimmable{
    public void fly(){
        System.out.println("Duck is flying");
    }

    public void swim(){
        System.out.println("Duck is swimming");
    }


public class Interfaces {    
public static void main(String[] args) {
    Duck duck = new Duck();
    duck.fly();
    duck.swim();

    Flyable f = duck;
    f.fly();

    Swimmable s = duck;
    s.swim();
}

}
}