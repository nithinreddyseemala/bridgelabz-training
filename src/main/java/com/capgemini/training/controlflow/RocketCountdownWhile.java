import java.util.Scanner;

public class RocketCountdownWhile {
    public static void main(String[] args) {
        // Create a Scanner object for user input
        Scanner input = new Scanner(System.in);

        // Initialize countdown counter from user input
        int counter = input.nextInt();

        // Countdown from counter down to 1 using a while loop
        while (counter >= 1) {
            System.out.println(counter);
            counter--;
        }

        // Close the Scanner stream
        input.close();
    }
}