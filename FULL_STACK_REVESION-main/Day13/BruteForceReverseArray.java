import java.util.Scanner;
public class BruteForceReverseArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] a = new int[n], reverse = new int[n];
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();
        for (int i = 0; i < n; i++) reverse[i] = a[n - 1 - i];
        for (int x : reverse) System.out.print(x + " ");
    }
}
