import java.util.Scanner;

public class SumUntilZeroOrNegative {
    public static void main(String[] args) {
        // Create a Scanner object for user input
        Scanner input = new Scanner(System.in);

        // Initialize total sum
        double total = 0.0;

        // Infinite loop broken when user enters 0 or a negative number
        while (true) {
            double value = input.nextDouble();
            if (value <= 0) {
                break;
            }
            total += value;
        }

        // Display total and close Scanner
        System.out.println("Total sum is " + total);
        input.close();
    }
}