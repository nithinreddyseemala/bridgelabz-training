import java.util.Scanner;

public class GreatestFactorWhile {
    public static void main(String[] args) {
        // Create Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Read integer input and initialize greatestFactor and counter
        int number = input.nextInt();
        int greatestFactor = 1;
        int counter = number - 1;

        // Search downward using while loop until counter reaches 1
        while (counter >= 1) {
            if (number % counter == 0) {
                greatestFactor = counter;
                break;
            }
            counter--;
        }

        // Print result and close Scanner
        System.out.println("Greatest factor of " + number + " besides itself is " + greatestFactor);
        input.close();
    }
}