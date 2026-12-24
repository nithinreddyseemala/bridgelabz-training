import java.util.Scanner;

public class TriangularParkRounds {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double side1 = input.nextDouble();
        double side2 = input.nextDouble();
        double side3 = input.nextDouble();

        double targetDistanceMeters = 5000.0; // 5 km = 5000 meters
        double perimeter = side1 + side2 + side3;
        double rounds = targetDistanceMeters / perimeter;

        System.out.println("The total number of rounds the athlete will run is " +
                rounds + " to complete 5 km");
        input.close();
    }
}