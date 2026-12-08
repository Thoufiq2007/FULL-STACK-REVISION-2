import java.util.Scanner;

public class CheckPowerOfTwo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        boolean result = false;

        if (n > 0) {
            while (n % 2 == 0) {
                n = n / 2;
            }

            if (n == 1) {
                result = true;
            }
        }

        if (result) {
            System.out.println("Power of 2");
        } else {
            System.out.println("Not a Power of 2");
        }
    }
}