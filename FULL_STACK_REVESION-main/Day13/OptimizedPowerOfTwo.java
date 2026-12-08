import java.util.Scanner;
public class OptimizedPowerOfTwo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println(n > 0 && (n & (n - 1)) == 0 ? "Power of 2" : "Not Power of 2");
    }
}
