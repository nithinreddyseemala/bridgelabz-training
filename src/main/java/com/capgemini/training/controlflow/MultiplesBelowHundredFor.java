import java.util.Scanner;

public class MultiplesBelowHundredFor {
    public static void main(String[] args) {
        // Create Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Read number
        int number = input.nextInt();

        // Check that number is a positive integer less than 100
        if (number > 0 && number < 100) {
            // Iterate backward from 100 to 1 and print multiples of number
            for (int i = 100; i >= 1; i--) {
                if (i % number != 0) {
                    continue;
                }
                System.out.println(i);
            }
        } else {
            System.out.println("Please enter a positive integer less than 100.");
        }

        // Close Scanner stream
        input.close();
    }
}