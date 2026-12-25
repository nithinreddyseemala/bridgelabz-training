import java.util.Scanner;

public class PrimeNumberCheck {
    public static void main(String[] args) {
        // Create Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Read integer input
        int number = input.nextInt();

        // Prime checks apply to numbers greater than 1
        boolean isPrime = number > 1;

        // Check divisibility from 2 up to number - 1
        for (int i = 2; i < number; i++) {
            if (number % i == 0) {
                isPrime = false;
                break;
            }
        }

        // Print result and close Scanner
        if (isPrime) {
            System.out.println(number + " is a prime number");
        } else {
            System.out.println(number + " is not a prime number");
        }
        input.close();
    }
}