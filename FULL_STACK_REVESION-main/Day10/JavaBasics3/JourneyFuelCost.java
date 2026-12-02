import java.util.Scanner;

public class JourneyFuelCost {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter distance (km): ");
        double distance = sc.nextDouble();
        System.out.print("Enter mileage (km/l): ");
        double mileage = sc.nextDouble();
        System.out.print("Enter fuel price per litre: ");
        double price = sc.nextDouble();
        if (distance < 0 || mileage <= 0 || price < 0) System.out.println("Invalid input.");
        else System.out.printf("Fuel cost: %.2f%n", (distance / mileage) * price);
    }
}
