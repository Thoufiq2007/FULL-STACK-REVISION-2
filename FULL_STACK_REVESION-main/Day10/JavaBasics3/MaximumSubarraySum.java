import java.util.Scanner;

public class MaximumSubarraySum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter array size: ");
        int n = sc.nextInt();
        if (n <= 0) { System.out.println("Invalid size."); return; }
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();
        long current = a[0], best = a[0];
        for (int i = 1; i < n; i++) { current = Math.max(a[i], current + a[i]); best = Math.max(best, current); }
        System.out.println("Maximum contiguous subarray sum: " + best);
    }
}
