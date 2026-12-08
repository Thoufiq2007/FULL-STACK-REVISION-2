import java.util.Scanner;
public class BruteForceRemoveSortedDuplicates {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] a = new int[n], result = new int[n];
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();
        int size = 0;
        for (int i = 0; i < n; i++) {
            boolean exists = false;
            for (int j = 0; j < size; j++) if (result[j] == a[i]) exists = true;
            if (!exists) result[size++] = a[i];
        }
        for (int i = 0; i < size; i++) System.out.print(result[i] + " ");
    }
}
