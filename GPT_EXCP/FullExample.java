package GPT_EXCP;
import java.io.IOException;
public class FullExample
{
    public static void main(String[] args) {
        try {
            performOperation();
        } catch (IOException e) {
            System.out.println("\n--- Inside catch block ---");

            // Using getMessage()
            System.out.println("getMessage(): " + e.getMessage());

            // Using toString()
            System.out.println("toString(): " + e.toString());

            // Using printStackTrace()
            System.out.println("printStackTrace(): ");
            e.printStackTrace();
        }

        System.out.println("\nProgram ended.");
    }

    // Using throws in method signature
    static void performOperation() throws IOException {
        int number = 5;

        if (number == 5) {
            // Using throw to throw an exception
            throw new IOException("This is a custom IOException thrown!");
        }

        System.out.println("Operation performed successfully.");
    }
}
