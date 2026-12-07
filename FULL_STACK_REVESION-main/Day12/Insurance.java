
import java.util.Scanner;

public class Insurance {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter vehicle type (bike/car/truck): ");
        String type = sc.next();

        System.out.print("Enter vehicle age: ");
        int age = sc.nextInt();

        System.out.print("Enter engine capacity: ");
        int cc = sc.nextInt();

        double premium = 0;

        switch (type.toLowerCase()) {
            case "bike":
                premium = 2000;
                break;

            case "car":
                premium = 5000;
                break;

            case "truck":
                premium = 10000;
                break;

            default:
                System.out.println("Invalid Vehicle Type");
                sc.close();
                return;
        }

        if (age > 10) {
            premium = premium + premium * 0.20;
        }

        if (cc > 1500) {
            premium = premium + premium * 0.15;
        }

        System.out.println("Insurance Premium: Rs. " + premium);

        sc.close();
    }
}
