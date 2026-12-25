import java.util.Scanner;

public class EmployeeBonus {
    public static void main(String[] args) {
        // Create a Scanner object for user input
        Scanner input = new Scanner(System.in);

        // Read salary and years of service
        double salary = input.nextDouble();
        int yearsOfService = input.nextInt();

        // Calculate 5% bonus if service is more than 5 years
        double bonus = 0.0;
        if (yearsOfService > 5) {
            bonus = salary * 0.05;
        }

        // Print bonus amount and close Scanner
        System.out.println("The bonus amount is " + bonus);
        input.close();
    }
}