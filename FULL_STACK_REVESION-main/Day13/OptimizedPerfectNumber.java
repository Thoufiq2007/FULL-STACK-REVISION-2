import java.util.Scanner;
public class OptimizedPerfectNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int sum = n > 1 ? 1 : 0;
        for (int i = 2; i <= n / i; i++) {
            if (n % i == 0) {
                sum += i;
                if (i != n / i) sum += n / i;
            }
        }
        System.out.println(n > 1 && sum == n ? "Perfect Number" : "Not Perfect Number");
    }
}
