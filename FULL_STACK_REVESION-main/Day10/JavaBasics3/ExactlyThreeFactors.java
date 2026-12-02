import java.util.Scanner;

public class ExactlyThreeFactors {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter N: ");
        int n = sc.nextInt();
        for (int p = 2; p * p <= n; p++) {
            boolean prime = true;
            for (int d = 2; d * d <= p; d++) if (p % d == 0) { prime = false; break; }
            if (prime && p * p <= n) System.out.print((p * p) + " ");
        }
        System.out.println();
    }
}
