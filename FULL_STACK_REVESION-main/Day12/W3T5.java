
import java.util.Scanner;

class Product {
    int productId;
    String name;
    double price;
    int quantity;

    Product(int productId, String name, double price, int quantity) {
        this.productId = productId;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    void displayBill() {
        double totalPrice = price * quantity;
        double discount = 0;

        if (quantity >= 10) {
            discount = totalPrice * 0.20;
        } else if (quantity >= 5) {
            discount = totalPrice * 0.10;
        } else if (quantity >= 3) {
            discount = totalPrice * 0.05;
        }

        double finalAmount = totalPrice - discount;

        System.out.println("\n----- Product Bill -----");
        System.out.println("Product ID: " + productId);
        System.out.println("Product Name: " + name);
        System.out.println("Price: " + price);
        System.out.println("Quantity: " + quantity);
        System.out.println("Total Price: " + totalPrice);
        System.out.println("Discount: " + discount);
        System.out.println("Final Amount: " + finalAmount);
    }
}

public class W3T5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of products: ");
        int n = sc.nextInt();

        Product[] products = new Product[n];

        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter Product Details:");

            System.out.print("Enter Product ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Product Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Price: ");
            double price = sc.nextDouble();

            System.out.print("Enter Quantity: ");
            int quantity = sc.nextInt();

            products[i] = new Product(id, name, price, quantity);
        }

        for (int i = 0; i < n; i++) {
            products[i].displayBill();
        }

        sc.close();
    }
}
