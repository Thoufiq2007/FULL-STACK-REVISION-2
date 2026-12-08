import java.util.Scanner;

public class PrintPowersOfTwo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int power = 1;

        while (power <= n) {
            System.out.print(power + " ");
            power = power * 2;
        }
    }
}