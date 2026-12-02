import java.util.Scanner;

public class FoodOrderingSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("1.Idli ₹30  2.Dosa ₹50  3.Poori ₹40  4.Meals ₹100");
        System.out.print("Choose item and quantity: ");
        int choice = sc.nextInt(), quantity = sc.nextInt();
        int price;
        switch (choice) {
            case 1: price = 30; break;
            case 2: price = 50; break;
            case 3: price = 40; break;
            case 4: price = 100; break;
            default: System.out.println("Invalid item."); return;
        }
        if (quantity <= 0) System.out.println("Invalid quantity.");
        else System.out.println("Total bill: ₹" + (price * quantity));
    }
}
