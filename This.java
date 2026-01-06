// public class This {
//     String name;
//     int age;
     

//     This(String name){
//         this.name = name;
//         this.age = 19;

//     }

//     void dispalay(){
//         System.out.println(("Name: " + this.name + "," + " Age: " + this.age));
//     }

//     public static void main(String[] args) {
//         This t1 = new This("Akki");
//         t1.dispalay();
//     }
// }

class This{
    void Show(){
        System.out.println("hey");
    }

    void dispalay(){
        this.Show();

    }


    public static void main(String[] args){
        This t1 = new This();

        t1.dispalay();
    }
}