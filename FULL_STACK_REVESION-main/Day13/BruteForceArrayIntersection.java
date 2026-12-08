import java.util.Scanner;
public class BruteForceArrayIntersection {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();
        int m = sc.nextInt();
        int[] b = new int[m];
        for (int i = 0; i < m; i++) b[i] = sc.nextInt();
        boolean[] used = new boolean[m];
        for (int x : a) {
            for (int j = 0; j < m; j++) {
                if (x == b[j] && !used[j]) {
                    System.out.print(x + " ");
                    used[j] = true;
                    break;
                }
            }
        }
    }
}
