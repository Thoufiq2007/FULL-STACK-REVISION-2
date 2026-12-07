
import java.util.Scanner;

public class Rotate {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int[] a = new int[n];

        System.out.println("Enter array elements:");

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        System.out.print("Enter rotation count: ");
        int k = sc.nextInt();

        k = k % n;

        for (int r = 1; r <= k; r++) {

            int first = a[0];

            for (int i = 0; i < n - 1; i++) {
                a[i] = a[i + 1];
            }

            a[n - 1] = first;
        }

        System.out.println("Rotated Array:");

        for (int i = 0; i < n; i++) {
            System.out.print(a[i] + " ");
        }

        sc.close();
    }
}
