import java.util.Scanner;

public class ArmstrongNumberCheck {
    public static void main(String[] args) {
        // Create Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Read number and initialize sum and originalNumber copy
        int number = input.nextInt();
        int sum = 0;
        int originalNumber = number;

        // Sum the cubes of each digit using a while loop
        while (originalNumber != 0) {
            int digit = originalNumber % 10;
            sum += digit * digit * digit;
            originalNumber = originalNumber / 10;
        }

        // Check if the sum of cubes equals the input number
        if (sum == number) {
            System.out.println(number + " is an Armstrong number");
        } else {
            System.out.println(number + " is not an Armstrong number");
        }

        // Close Scanner stream
        input.close();
    }
}