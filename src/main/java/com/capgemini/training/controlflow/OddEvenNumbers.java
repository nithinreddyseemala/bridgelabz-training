import java.util.Scanner;

public class OddEvenNumbers {
    public static void main(String[] args) {
        // Create a Scanner object for user input
        Scanner input = new Scanner(System.in);

        // Read integer input
        int number = input.nextInt();

        // Check for a natural number
        if (number >= 1) {
            // Iterate from 1 to number and classify each as odd or even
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

        // Close the Scanner stream
        input.close();
    }
}