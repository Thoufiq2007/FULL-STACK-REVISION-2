import java.util.Scanner;

public class MajorityElementFinder {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter array size: ");
        int n = sc.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();
        int candidate = 0, count = 0;
        for (int v : a) { if (count == 0) candidate = v; count += (v == candidate) ? 1 : -1; }
        count = 0;
        for (int v : a) if (v == candidate) count++;
        if (count > n / 2) System.out.println("Majority element: " + candidate);
        else System.out.println("No majority element");
    }
}
