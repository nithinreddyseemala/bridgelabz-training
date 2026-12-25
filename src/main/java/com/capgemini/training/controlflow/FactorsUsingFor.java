import java.util.Scanner;

public class FactorsUsingFor {
    public static void main(String[] args) {
        // Create Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Read integer input
        int number = input.nextInt();

        // Check for positive integer and find factors below number
        if (number > 0) {
            for (int i = 1; i < number; i++) {
                if (number % i == 0) {
                    System.out.println(i);
                }
            }
        } else {
            System.out.println("Please enter a positive integer.");
        }

        // Close Scanner stream
        input.close();
    }
}