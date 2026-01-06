// Define a class that implements Runnable (renamed to avoid conflicts)
class StudentRunnable implements Runnable {
    private String name;
    private int rollNo;

    // Constructor
    StudentRunnable(String name, int rollNo) {
        this.name = name;
        this.rollNo = rollNo;
    }

    // Implement run() method
    public void run() {
        System.out.println("Student Name: " + name);
        System.out.println("Roll Number: " + rollNo);
    }
}

// Main class
public class StudentImpli {
    public static void main(String[] args) {
        // Create student objects
        StudentRunnable s1 = new StudentRunnable("Akash", 101);
        StudentRunnable s2 = new StudentRunnable("Neha", 102);

        // Create threads and start them
        Thread t1 = new Thread(s1);
        Thread t2 = new Thread(s2);

        t1.start();
        t2.start();
    }
}




