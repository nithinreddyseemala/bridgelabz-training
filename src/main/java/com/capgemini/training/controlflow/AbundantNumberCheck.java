import java.util.Scanner;

public class AbundantNumberCheck {
    public static void main(String[] args) {
        // Create Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Read integer input and initialize divisor sum
        int number = input.nextInt();
        int sum = 0;

        // Sum all proper divisors from 1 to number - 1
        for (int i = 1; i < number; i++) {
            if (number % i == 0) {
                sum += i;
            }
        }

        // Check if sum of proper divisors exceeds the number itself
        if (sum > number) {
            System.out.println("Abundant Number");
        } else {
            System.out.println("Not an Abundant Number");
        }

        // Close Scanner stream
        input.close();
    }
}