import java.util.Scanner;

public class SmallestOfThree {
    public static void main(String[] args) {
        // Create a Scanner object for user input
        Scanner input = new Scanner(System.in);

        // Read three numbers
        int number1 = input.nextInt();
        int number2 = input.nextInt();
        int number3 = input.nextInt();

        // Check if the first number is the smallest
        boolean isFirstSmallest = (number1 <= number2) && (number1 <= number3);

        // Print the result and close Scanner
        System.out.println("Is the first number the smallest? " + isFirstSmallest);
        input.close();
    }
}