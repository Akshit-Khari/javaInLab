// use this keyword to call the constructor of the current class
class Student{
    String name;
    int age;

    Student(String n, int a){
        this.name = n;
        this.age = a;
    }

    void display(){
            System.out.println("Name: " + name + " Age: " + age);
        }
    
}
public class Main{
    public static void main(String[] args){
        Student s1 = new Student("Akki", 19);
        Student s2 = new Student("john" ,20);

        s1.display();
        s2.display();
    }
}