import java.util.Scanner;

public class HarshadNumberCheck {
    public static void main(String[] args) {
        // Create Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Read integer input and initialize sum of digits
        int number = input.nextInt();
        int sum = 0;
        int temp = Math.abs(number);

        // Compute sum of digits using a while loop
        while (temp != 0) {
            sum += temp % 10;
            temp = temp / 10;
        }

        // Check if number is divisible by the sum of its digits
        if (sum != 0 && number % sum == 0) {
            System.out.println("Harshad Number");
        } else {
            System.out.println("Not a Harshad Number");
        }

        // Close Scanner stream
        input.close();
    }
}