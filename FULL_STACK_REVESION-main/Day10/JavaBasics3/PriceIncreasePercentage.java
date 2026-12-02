import java.util.Scanner;

public class PriceIncreasePercentage {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter old price and new price: ");
        double oldPrice = sc.nextDouble(), newPrice = sc.nextDouble();
        if (oldPrice <= 0 || newPrice < 0) System.out.println("Invalid price.");
        else System.out.printf("Percentage change: %.2f%%%n", ((newPrice - oldPrice) / oldPrice) * 100);
    }
}
