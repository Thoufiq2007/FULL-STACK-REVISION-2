import java.util.Scanner;

public class RestaurantBillSplitter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter total bill: ");
        double bill = sc.nextDouble();
        System.out.print("Enter number of people: ");
        int people = sc.nextInt();
        if (bill < 0 || people <= 0) System.out.println("Invalid input.");
        else System.out.printf("Each person pays: %.2f%n", bill / people);
    }
}
