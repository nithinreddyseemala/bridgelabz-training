import java.util.Scanner;

public class SumUntilZero {
    public static void main(String[] args) {
        // Create a Scanner object for user input
        Scanner input = new Scanner(System.in);

        // Initialize total and read first number
        double total = 0.0;
        double value = input.nextDouble();

        // Keep adding values until the user enters 0
        while (value != 0) {
            total += value;
            value = input.nextDouble();
        }

        // Print total outside the loop and close Scanner
        System.out.println("Total sum is " + total);
        input.close();
    }
}