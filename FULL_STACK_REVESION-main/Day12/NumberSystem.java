
import java.util.Scanner;

public class NumberSystem {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a positive number: ");
        int num = sc.nextInt();

        if (num < 0) {
            System.out.println("Invalid Number");
        } else {
            System.out.println("Binary: " + convert(num, 2));
            System.out.println("Octal: " + convert(num, 8));
            System.out.println("Hexadecimal: " + convert(num, 16));
        }

        sc.close();
    }

    static String convert(int num, int base) {

        char[] digits = "0123456789ABCDEF".toCharArray();

        if (num == 0) {
            return "0";
        }

        String result = "";

        while (num > 0) {
            int rem = num % base;
            result = digits[rem] + result;
            num = num / base;
        }

        return result;
    }
}
