
import java.util.Scanner;

public class Binary {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a positive number: ");
        int num = sc.nextInt();

        int temp = num;
        int binary = 0;
        int place = 1;

        if (num <= 0) {
            System.out.println("Enter a positive number");
        } else {
            while (temp > 0) {
                int rem = temp % 2;
                binary = binary + rem * place;
                place = place * 10;
                temp = temp / 2;
            }

            System.out.println("Binary: " + binary);
        }

        sc.close();
    }
}
