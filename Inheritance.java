// class Animal{  // parent class 
//     void Sound(){
//         System.out.println("Animal makes a sound");
//     }
// }

// // child class 

// class Dog extends Animal{

//     void Sound(){
//         System.out.println("Dog barks");
//     }
// }

// public class Inheritance {
//     public static void main(String[] args) {
//         Dog d1 = new Dog();
//         Animal a1 = new Animal();   
//         d1.Sound(); // it will call the child class method
//         a1.Sound(); // it will call the parent class method
//     }
// }


// SINGLE INHERITANCE

// class Animal{
//     void eat(){
//         System.out.println("Eating.....");
//     }
// }

// class Dog extends Animal{
//     void brak(){
//         System.out.println("Barking.....");
//     }
// }


// MULTILEVEL INHERITANCE

// class Animal{
//     void eat(){
//         System.out.println("eat....");
//     }
// }

// class Dog extends Animal{
//     void bark(){
//         System.out.println("barking....");
//     }
// }

// class Puppy extends Dog{
//     void weep(){
//         System.out.println("weeping...");
//     }
// }


// Hierarchial inheritance

// class Animal{
//     void eat(){
//         System.out.println("Eating....");
//     }
// }

// class Dog extends Animal{
//     void bark(){
//         System.out.println("Barking....");
//     }
// }

// class Cat extends Animal{
//     void meow(){
//         System.out.println("meowing...");
//     }

// }

// MULTILEVEL INHERITANCE

interface Flyer{
    void fly();
}

interface Swimmer{
    void swim();
    
}

class Duck implements Flyer , Swimmer{
    public void fly(){
        System.out.println("flying ");
    }

    public void swim(){
        System.out.println("swimming");
    }

}

public class Inheritance{
    public static void main(String[] args){
        Duck s1 = new Duck() ;
        Duck f1 = new Duck(); 
        
        s1.swim();
        f1.fly();
        
        
    }
}