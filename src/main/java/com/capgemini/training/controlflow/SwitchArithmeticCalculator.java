import java.util.Scanner;

public class SwitchArithmeticCalculator {
    public static void main(String[] args) {
        // Create Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Read two double operands and operator string
        double first = input.nextDouble();
        double second = input.nextDouble();
        String op = input.next();

        // Perform arithmetic operation based on operator
        switch (op) {
            case "+":
                System.out.println("Result: " + (first + second));
                break;
            case "-":
                System.out.println("Result: " + (first - second));
                break;
            case "*":
                System.out.println("Result: " + (first * second));
                break;
            case "/":
                if (second != 0) {
                    System.out.println("Result: " + (first / second));
                } else {
                    System.out.println("Error: Division by zero");
                }
                break;
            default:
                System.out.println("Invalid Operator");
                break;
        }

        // Close Scanner stream
        input.close();
    }
}