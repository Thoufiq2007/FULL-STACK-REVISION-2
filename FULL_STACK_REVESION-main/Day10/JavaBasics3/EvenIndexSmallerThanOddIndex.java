import java.util.Scanner;

public class EvenIndexSmallerThanOddIndex {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter array size: ");
        int n = sc.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();
        java.util.Arrays.sort(a);
        for (int i = 0; i + 1 < n; i += 2) { int t = a[i]; a[i] = a[i + 1]; a[i + 1] = t; }
        for (int v : a) System.out.print(v + " ");
    }
}
