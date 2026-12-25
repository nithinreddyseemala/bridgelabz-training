import java.util.Scanner;

public class FactorialFor {
    public static void main(String[] args) {
        // Create a Scanner object for user input
        Scanner input = new Scanner(System.in);

        // Read integer from user
        int number = input.nextInt();

        // Check for a natural number
        if (number >= 1) {
            long factorial = 1;

            // Compute factorial using a for loop
            for (int i = 1; i <= number; i++) {
                factorial *= i;
            }

            System.out.println("Factorial of " + number + " is " + factorial);
        } else {
            System.out.println("Please enter a natural number (greater than 0).");
        }

        // Close the Scanner stream
        input.close();
    }
}