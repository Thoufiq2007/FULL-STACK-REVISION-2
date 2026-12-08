import java.util.Scanner;
public class OptimizedLCM {
    static long gcd(long a, long b) {
        while (b != 0) {
            long temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long a = Math.abs((long) sc.nextInt()), b = Math.abs((long) sc.nextInt());
        if (a == 0 || b == 0) System.out.println(0);
        else System.out.println((a / gcd(a, b)) * b);
    }
}
