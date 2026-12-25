import java.util.Scanner;

public class TableSixToNine {
    public static void main(String[] args) {
        // Create Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Read target number
        int number = input.nextInt();

        // Print multiplication table for multipliers 6 through 9
        for (int i = 6; i <= 9; i++) {
            int product = number * i;
            System.out.println(number + " * " + i + " = " + product);
        }

        // Close Scanner stream
        input.close();
    }
}