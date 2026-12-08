import java.util.Scanner;
public class OptimizedRemoveSortedDuplicates {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();
        if (n == 0) return;
        int size = 1;
        for (int i = 1; i < n; i++) if (a[i] != a[size - 1]) a[size++] = a[i];
        for (int i = 0; i < size; i++) System.out.print(a[i] + " ");
    }
}
