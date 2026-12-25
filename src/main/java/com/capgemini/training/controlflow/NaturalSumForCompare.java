import java.util.Scanner;

public class NaturalSumForCompare {
    public static void main(String[] args) {
        // Create a Scanner object for user input
        Scanner input = new Scanner(System.in);

        // Read number from user
        int n = input.nextInt();

        // Verify n is a natural number
        if (n >= 1) {
            // Compute sum using a for loop
            int loopSum = 0;
            for (int i = 1; i <= n; i++) {
                loopSum += i;
            }

            // Compute sum using the arithmetic formula
            int formulaSum = n * (n + 1) / 2;

            // Compare and print both results
            System.out.println("For loop sum: " + loopSum);
            System.out.println("Formula sum: " + formulaSum);
            System.out.println("Both computations match: " + (loopSum == formulaSum));
        } else {
            System.out.println("The number " + n + " is not a natural number");
        }

        // Close the Scanner stream
        input.close();
    }
}