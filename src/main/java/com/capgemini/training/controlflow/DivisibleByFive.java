import java.util.Scanner;

public class DivisibleByFive {
    public static void main(String[] args) {
        // Create a Scanner object for user input
        Scanner input = new Scanner(System.in);

        // Read the input number
        int number = input.nextInt();

        // Check divisibility by 5
        boolean isDivisible = (number % 5 == 0);

        // Print the result and close Scanner
        System.out.println("Is the number " + number + " divisible by 5? " + isDivisible);
        input.close();
    }
}