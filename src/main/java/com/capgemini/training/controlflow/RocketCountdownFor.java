import java.util.Scanner;

public class RocketCountdownFor {
    public static void main(String[] args) {
        // Create a Scanner object for user input
        Scanner input = new Scanner(System.in);

        // Read starting value for the countdown
        int counter = input.nextInt();

        // Countdown from counter down to 1 using a for loop
        for (int i = counter; i >= 1; i--) {
            System.out.println(i);
        }

        // Close the Scanner stream
        input.close();
    }
}