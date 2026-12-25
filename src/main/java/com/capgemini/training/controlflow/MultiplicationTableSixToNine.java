import java.util.Scanner;

public class MultiplicationTableSixToNine {
    public static void main(String[] args) {
        // Create a Scanner object for user input
        Scanner input = new Scanner(System.in);

        // Read integer input
        int number = input.nextInt();

        // Print multiplication table for i from 6 to 9
        for (int i = 6; i <= 9; i++) {
            int result = number * i;
            System.out.println(number + " * " + i + " = " + result);
        }

        // Close the Scanner stream
        input.close();
    }
}