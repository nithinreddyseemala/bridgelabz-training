import java.util.Scanner;

public class ServiceBonusCalculator {
    public static void main(String[] args) {
        // Create Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Read salary and years of service
        double salary = input.nextDouble();
        int yearsOfService = input.nextInt();

        // Grant 5% bonus if years of service exceed 5
        double bonusAmount = 0.0;
        if (yearsOfService > 5) {
            bonusAmount = salary * 0.05;
        }

        // Print bonus amount and close Scanner
        System.out.println("The bonus amount is " + bonusAmount);
        input.close();
    }
}