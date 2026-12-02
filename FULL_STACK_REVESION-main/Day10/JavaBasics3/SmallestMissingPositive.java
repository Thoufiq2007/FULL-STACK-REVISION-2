import java.util.Scanner;

public class SmallestMissingPositive {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter array size: ");
        int n = sc.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();
        for (int i = 0; i < n; i++) {
            while (a[i] > 0 && a[i] <= n && a[a[i] - 1] != a[i]) {
                int t = a[i]; a[i] = a[t - 1]; a[t - 1] = t;
            }
        }
        int answer = n + 1;
        for (int i = 0; i < n; i++) if (a[i] != i + 1) { answer = i + 1; break; }
        System.out.println("Smallest missing positive: " + answer);
    }
}
