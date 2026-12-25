import java.util.Scanner;

public class PowerUsingFor {
    public static void main(String[] args) {
        // Create Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Read base number and exponent power
        int number = input.nextInt();
        int power = input.nextInt();

        // Check for positive integers and compute power using a for loop
        if (number > 0 && power > 0) {
            long result = 1;
            for (int i = 1; i <= power; i++) {
                result *= number;
            }
            System.out.println(number + " raised to the power " + power + " is " + result);
        } else {
            System.out.println("Please enter positive integers for both number and power.");
        }

        // Close Scanner stream
        input.close();
    }
}