import java.io.FileReader;
import java.io.IOException;

public class TestException {
    static void checkAge(int age) throws InvalidException {
        if (age < 18) {
            throw new InvalidException("Age must be 18 0r above");
        }
        System.out.println("Eligible for voting!");
    }

    public static void main(String[] args) {
        try {
            checkAge(15);
        } catch (InvalidException e) {
            System.out.println("Caught Exception: " + e.getMessage());
        }
    }
}
