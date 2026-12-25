import java.util.Scanner;

public class GregorianLeapYearSingleIf {
    public static void main(String[] args) {
        // Create Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Read year input
        int year = input.nextInt();

        // Determine leap year using a single if condition with && and ||
        if (year >= 1582 && (year % 400 == 0 || (year % 4 == 0 && year % 100 != 0))) {
            System.out.println("The Year is a Leap Year");
        } else {
            System.out.println("The Year is not a Leap Year");
        }

        // Close Scanner stream
        input.close();
    }
}