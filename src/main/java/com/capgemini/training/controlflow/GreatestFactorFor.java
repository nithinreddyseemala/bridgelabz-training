import java.util.Scanner;

public class GreatestFactorFor {
    public static void main(String[] args) {
        // Create Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Read integer input and initialize greatestFactor
        int number = input.nextInt();
        int greatestFactor = 1;

        // Search downward from number - 1 to 1 for the largest proper factor
        for (int i = number - 1; i >= 1; i--) {
            if (number % i == 0) {
                greatestFactor = i;
                break;
            }
        }

        // Print result and close Scanner
        System.out.println("Greatest factor of " + number + " besides itself is " + greatestFactor);
        input.close();
    }
}