import java.util.Scanner;

public class GregorianLeapYearIfElse {
    public static void main(String[] args) {
        // Create Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Read year input
        int year = input.nextInt();

        // Part 1: Multiple if-else statements for Gregorian calendar (>= 1582)
        if (year < 1582) {
            System.out.println("Year must be 1582 or later for the Gregorian calendar.");
        } else if (year % 400 == 0) {
            System.out.println(year + " is a Leap Year");
        } else if (year % 100 == 0) {
            System.out.println(year + " is not a Leap Year");
        } else if (year % 4 == 0) {
            System.out.println(year + " is a Leap Year");
        } else {
            System.out.println(year + " is not a Leap Year");
        }

        // Part 2: Single if statement with multiple logical operators
        if (year >= 1582 && (year % 400 == 0 || (year % 4 == 0 && year % 100 != 0))) {
            System.out.println("Single-if check: " + year + " is a Leap Year");
        }

        // Close Scanner stream
        input.close();
    }
}