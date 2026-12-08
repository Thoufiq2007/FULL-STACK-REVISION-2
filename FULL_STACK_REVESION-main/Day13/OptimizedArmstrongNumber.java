import java.util.Scanner;
public class OptimizedArmstrongNumber {
    static int power(int base, int exponent) {
        int result = 1;
        for (int i = 0; i < exponent; i++) result *= base;
        return result;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int value = Math.abs(n);
        int digits = (value == 0) ? 1 : 0;
        int temp = value;
        while (temp > 0) {
            digits++;
            temp /= 10;
        }
        int sum = 0;
        temp = value;
        if (temp == 0) sum = 0;
        while (temp > 0) {
            sum += power(temp % 10, digits);
            temp /= 10;
        }
        System.out.println(n >= 0 && sum == n ? "Armstrong" : "Not Armstrong");
    }
}
