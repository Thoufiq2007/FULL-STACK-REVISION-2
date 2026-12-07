
import java.util.Scanner;

public class A {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter order amount: ");
        double amount = sc.nextDouble();

        System.out.print("Enter distance: ");
        double distance = sc.nextDouble();

        System.out.print("Premium member? (yes/no): ");
        String member = sc.next();

        double charge = 0;

        if (amount <= 1000) {
            charge = 50;

            if (distance > 10) {
                charge = charge + (distance - 10) * 10;
            }
        }

        if (member.equalsIgnoreCase("yes")) {
            charge = charge * 0.5;
        }

        System.out.println("Delivery Charge: Rs. " + charge);
        System.out.println("Total Amount: Rs. " + (amount + charge));

        sc.close();
    }
}
