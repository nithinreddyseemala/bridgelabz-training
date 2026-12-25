import java.util.Scanner;

public class ParityRangePrinter {
    public static void main(String[] args) {
        // Create Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Read input integer
        int number = input.nextInt();

        // Validate that number is a natural number (>= 1)
        if (number >= 1) {
            // Print odd or even for every integer from 1 to number
            for (int i = 1; i <= number; i++) {
                if (i % 2 == 0) {
                    System.out.println(i + " is an even number");
                } else {
                    System.out.println(i + " is an odd number");
                }
            }
        } else {
            System.out.println("The number " + number + " is not a natural number");
        }

        // Close Scanner stream
        input.close();
    }
}