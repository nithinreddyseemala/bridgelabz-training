import java.util.Scanner;

public class IntegerDigitCounter {
    public static void main(String[] args) {
        // Create Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Read integer input and initialize digit counter
        int number = input.nextInt();
        int count = 0;

        // Handle 0 explicitly or loop until number becomes 0
        if (number == 0) {
            count = 1;
        } else {
            int temp = number;
            while (temp != 0) {
                temp = temp / 10;
                count++;
            }
        }

        // Print digit count and close Scanner
        System.out.println("Number of digits: " + count);
        input.close();
    }
}