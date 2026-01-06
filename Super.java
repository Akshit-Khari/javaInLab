// class Prents{
//     Prents(){
//         System.out.println("this is prents constructor.");
//     }
// }

// class Child extends Prents{
//      Child(){

//         super();// call prents constuctor
//         System.out.println("this is child constructor.");
//     }
//     void showChild(){
//         System.out.println("this is child method.");
//     }
// }

// public class Super{
//     public static void main(String[] args){
//         Child c1 = new Child();

//         // call the instance method instead of trying to call the constructor
//         c1.showChild();

//     }
// }

//To access parent class methods that are overridden in the child class

class prents{
    void show(){
        System.out.println("this is prents class method !");
    }
}

class Child extends Prents{
    @Override
    void show(){
        System.out.println("this is child class method !");
    }
}

    void display(){
        super.show();
        show();
}

public class Super{
    public static void main(String[] args){
        Child c1 = new Child();

        c1.display();
    }
}