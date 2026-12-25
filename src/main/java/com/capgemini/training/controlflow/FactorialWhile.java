import java.util.Scanner;

public class FactorialWhile {
    public static void main(String[] args) {
        // Create a Scanner object for user input
        Scanner input = new Scanner(System.in);

        // Read integer from user
        int number = input.nextInt();

        // Check for a positive integer
        if (number > 0) {
            long factorial = 1;
            int i = 1;

            // Compute factorial using a while loop
            while (i <= number) {
                factorial *= i;
                i++;
            }

            System.out.println("Factorial of " + number + " is " + factorial);
        } else {
            System.out.println("Please enter a positive integer.");
        }

        // Close the Scanner stream
        input.close();
    }
}