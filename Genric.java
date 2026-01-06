import java.util.Scanner;

class Student<T, U, V> {
    T name;
    U rollNo;
    V marks;

    Student(T name, U rollNo, V marks) {
        this.name = name;
        this.rollNo = rollNo;
        this.marks = marks;
    }

    void display() {
        System.out.println("Student Name: " + name);
        System.out.println("Roll Number: " + rollNo);
        System.out.println("Marks: " + marks);
    }
}

public class Genric {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter student name: ");
        String name = sc.nextLine();

        System.out.print("Enter roll number: ");
        int rollNo = sc.nextInt();

        System.out.print("Enter marks: ");
        double marks = sc.nextDouble();

        Student<String, Integer, Double> student = new Student<>(name, rollNo, marks);
        student.display();

        sc.close();
    }
}