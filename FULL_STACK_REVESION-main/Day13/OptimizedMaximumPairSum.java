import java.util.Scanner;
public class OptimizedMaximumPairSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        if (n < 2) {
            System.out.println("At least two elements required");
            return;
        }
        int largest = Integer.MIN_VALUE, second = Integer.MIN_VALUE;
        for (int i = 0; i < n; i++) {
            int x = sc.nextInt();
            if (x >= largest) {
                second = largest;
                largest = x;
            } else if (x > second) second = x;
        }
        System.out.println(largest + second);
    }
}
