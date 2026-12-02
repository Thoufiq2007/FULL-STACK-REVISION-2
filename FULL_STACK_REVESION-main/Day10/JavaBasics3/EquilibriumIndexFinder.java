import java.util.Scanner;

public class EquilibriumIndexFinder {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter array size: ");
        int n = sc.nextInt();
        int[] a = new int[n];
        long total = 0, left = 0;
        for (int i = 0; i < n; i++) { a[i] = sc.nextInt(); total += a[i]; }
        boolean found = false;
        for (int i = 0; i < n; i++) {
            total -= a[i];
            if (left == total) { System.out.println("Equilibrium index: " + i); found = true; }
            left += a[i];
        }
        if (!found) System.out.println("No equilibrium index");
    }
}
