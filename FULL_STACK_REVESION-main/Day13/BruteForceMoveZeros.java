import java.util.Scanner;
public class BruteForceMoveZeros {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] a = new int[n], result = new int[n];
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();
        int index = 0;
        for (int x : a) if (x != 0) result[index++] = x;
        while (index < n) result[index++] = 0;
        for (int x : result) System.out.print(x + " ");
    }
}
