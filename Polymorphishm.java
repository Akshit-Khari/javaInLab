// compile time polymorphism
// class MathOpreter{
//     int add(int a , int b){
//         return a+b;

//     }
//     int add(int a, int b , int c){
//         return a+b+c;

//     }
//     double add(double a, double b){
//         return a+b;
//     }


// }
// public class Polymorphishm{
//     public static void main(String[] args){

//         MathOpreter obj = new MathOpreter();

//         System.out.println("sum of two interger : " + obj.add(2,4));
//         System.out.println("sum of three interger : " + obj.add(5,4,1));
//         System.out.println("sum of two double : " + obj.add(2.2, 3.5));
//     }
// }


// RUN-TIME POLYMORPHISHM

class Animal{
    void move(){
        System.out.println("moving...");
    }
    void eat(){
        System.out.println("eating...");
    }
}
class Dog extends Animal{
    @Override
    void move(){
        System.out.println("running ...");

    }
    void bark(){
        System.out.println("barking...");
    }
}

public class Polymorphishm{
    public static void main(String[] args){
        Animal A1 = new Dog();
        A1.move();
        A1.eat();
    }
}