import java.util.Scanner;

public class BmiWeightStatus {
    public static void main(String[] args) {
        // Create Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Read weight in kg and height in cm
        double weightKg = input.nextDouble();
        double heightCm = input.nextDouble();

        // Convert height from cm to meters and compute BMI
        double heightMeters = heightCm / 100.0;
        double bmi = weightKg / (heightMeters * heightMeters);

        // Determine weight status from BMI table
        String status;
        if (bmi <= 18.4) {
            status = "Underweight";
        } else if (bmi <= 24.9) {
            status = "Normal";
        } else if (bmi <= 39.9) {
            status = "Overweight";
        } else {
            status = "Obese";
        }

        // Display BMI and status, then close Scanner
        System.out.println("BMI: " + bmi + " | Status: " + status);
        input.close();
    }
}