import java.util.Scanner;

public class ParcelShippingCharge {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter parcel weight in kg: ");
        double w = sc.nextDouble();
        if (w <= 0) System.out.println("Invalid weight.");
        else if (w <= 1) System.out.println("Shipping charge: ₹50");
        else if (w <= 5) System.out.println("Shipping charge: ₹100");
        else if (w <= 10) System.out.println("Shipping charge: ₹200");
        else System.out.println("Shipping charge: ₹300");
    }
}
