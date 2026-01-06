// // abstract classes 

// abstract class Animal{
//         // Abstract method (does not have a body)
//     abstract void makeSound();


// // Concrete method(with body)

// void sleep(){
//     System.out.println("Zzz");
//     }

// }

// class Dog extends Animal{
//     //providing implementation of abstract method
//     @Override
//     void makeSound(){
//         System.out.println("Woof");
//     }
// }

// // subclass cat inherits Animal

// class Cat extends Animal{
//     @Override
//     void makeSound(){
//         System.out.println("Meow");
//     }
// }


// public class Abstract{
//     public static void main(String[] args) {
//         Animal dog = new Dog(); // creating Dog object
//         Animal cat = new Cat();

//         dog.makeSound();
//         dog.sleep();

//         cat.makeSound();
//         cat.sleep();

//     }
// }


// abstract class Shape{

//     abstract double calculateArea();

// }

// class Circle extends Shape{
//     double radius;

//     Circle(double r){
//         this.radius = r;

//     }
//     double calculateArea(){
//         return Math.PI * radius * radius;
//     }
// }

// class Rectangle extends Shape{
//     double length, width;

//     Rectangle(double l, double w){
//         this.length = l;
//         this.width = w;
//     }

//     double calculateArea(){
//         return length * width;

//     }
// }

// public class Abstract{
//     public static void main(String[] args){
//         Shape circle = new Circle(5);
//         Shape rectangle = new Rectangle(4,6);

//         System.out.println("Area of Circle :"+ circle.calculateArea());
//         System.out.println("Area of Rectangle : " + rectangle.calculateArea());
//     }
// }


// Abstract Class with Constructor and Concrete Method
abstract class Animal{
    String name;

    // Constructor
    Animal(String name){
        this.name = name;
        
    }
    // Abstract method
    abstract void makeSound();
    // Concrete method
    void display(){
        System.out.println("Animal Name : " + name);
    }
}

class Dog extends Animal{
    Dog(String name){
        super(name);
    }

    void makeSound(){
        System.out.println("barkk...");
    }
}

public class Abstract{
    public static void main(String[] args){
        Animal dog = new Dog("dogu");
        dog.display();
        dog.makeSound();
    }
}