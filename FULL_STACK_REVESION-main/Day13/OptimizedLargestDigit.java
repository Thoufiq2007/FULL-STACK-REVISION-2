import java.util.Scanner;
public class OptimizedLargestDigit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Math.abs(sc.nextInt());
        int largest = 0;
        while (n > 0) {
            largest = Math.max(largest, n % 10);
            n /= 10;
        }
        System.out.println(largest);
    }
}
