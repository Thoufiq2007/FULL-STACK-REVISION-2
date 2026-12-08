import java.util.Scanner;
public class OptimizedMergeSortedArrays {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(), m = sc.nextInt();
        int[] a = new int[n], b = new int[m], result = new int[n + m];
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();
        for (int i = 0; i < m; i++) b[i] = sc.nextInt();
        int i = 0, j = 0, k = 0;
        while (i < n && j < m) result[k++] = (a[i] <= b[j]) ? a[i++] : b[j++];
        while (i < n) result[k++] = a[i++];
        while (j < m) result[k++] = b[j++];
        for (int x : result) System.out.print(x + " ");
    }
}
