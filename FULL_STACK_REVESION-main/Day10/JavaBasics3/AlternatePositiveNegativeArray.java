import java.util.Scanner;

public class AlternatePositiveNegativeArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter array size: ");
        int n = sc.nextInt();
        int[] a = new int[n], pos = new int[n], neg = new int[n];
        int p = 0, q = 0;
        for (int i = 0; i < n; i++) { a[i] = sc.nextInt(); if (a[i] >= 0) pos[p++] = a[i]; else neg[q++] = a[i]; }
        int i = 0, x = 0, y = 0;
        boolean takePos = p >= q;
        while (x < p || y < q) {
            if (takePos && x < p) a[i++] = pos[x++];
            else if (!takePos && y < q) a[i++] = neg[y++];
            else if (x < p) a[i++] = pos[x++];
            else a[i++] = neg[y++];
            takePos = !takePos;
        }
        for (int v : a) System.out.print(v + " ");
    }
}
