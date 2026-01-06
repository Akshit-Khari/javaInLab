// // static keyword using a variable
// class Counter {
//     static int count = 0;// static variable

//     Counter() {
//         count++;
//     }

//     void ShowCount() {
//         System.out.println("Count: " + count);
//     }
// }

// public class Static {
//     public static void main(String[] args) {
//         Counter c1 = new Counter();
//         Counter c2 = new Counter();
//         Counter c3 = new Counter();

//         c1.ShowCount();
//         c2.ShowCount();
//         c3.ShowCount();
//     }
// }

// static keyword using a method

// class Calculator{
//     static int add(int a, int b){ // static method
//         return a+b;
//     }

//     void instanceMethod(){
//         System.out.println("This is an instance method.");
//     }
// }

// public class Static{
//     public static void main(String[] args){
//         int sum = Calculator.add(5,10);// no need to create an object
//         System.out.print("sum is :" + sum);

//     }
// }

// static keyword using a static nested class

class Outer{
    static int data = 100;

    static class Inner{
        void display(){
            System.out.println("data is: " + data);
        }
    }
}


class Static{
    public static void main(String[] args) {
        Outer.Inner O1 = new Outer.Inner();
        O1.display();
    }
}