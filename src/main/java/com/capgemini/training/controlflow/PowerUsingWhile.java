import java.util.Scanner;

public class PowerUsingWhile {
    public static void main(String[] args) {
        // Create Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Read base number and exponent power
        int number = input.nextInt();
        int power = input.nextInt();

        // Initialize result and counter, then compute power using a while loop
        long result = 1;
        int counter = 0;
        while (counter < power) {
            result *= number;
            counter++;
        }

        // Print result and close Scanner
        System.out.println(number + " raised to the power " + power + " is " + result);
        input.close();
    }
}