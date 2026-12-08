import java.util.Scanner;
public class OptimizedMaximumSubarraySum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int current = 0, max = Integer.MIN_VALUE;
        for (int i = 0; i < n; i++) {
            int x = sc.nextInt();
            current = Math.max(x, current + x);
            max = Math.max(max, current);
        }
        System.out.println(max);
    }
}
