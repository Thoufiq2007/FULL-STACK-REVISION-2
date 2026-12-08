import java.util.*;
public class BruteForceMergeSortedArrays {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(), m = sc.nextInt();
        int[] a = new int[n + m];
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();
        for (int i = 0; i < m; i++) a[n + i] = sc.nextInt();
        Arrays.sort(a);
        for (int x : a) System.out.print(x + " ");
    }
}
