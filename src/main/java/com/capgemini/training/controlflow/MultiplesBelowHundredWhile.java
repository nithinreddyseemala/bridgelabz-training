import java.util.Scanner;

public class MultiplesBelowHundredWhile {
    public static void main(String[] args) {
        // Create Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Read number
        int number = input.nextInt();

        // Check that number is a positive integer less than 100
        if (number > 0 && number < 100) {
            // Print multiples of number below 100 using a while loop
            int multiple = number;
            while (multiple < 100) {
                System.out.println(multiple);
                multiple += number;
            }
        } else {
            System.out.println("Please enter a positive integer less than 100.");
        }

        // Close Scanner stream
        input.close();
    }
}