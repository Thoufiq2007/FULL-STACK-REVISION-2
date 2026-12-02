import java.util.Scanner;

public class OddOccurrenceElement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter array size: ");
        int n = sc.nextInt(), result = 0;
        int[] a = new int[n];
        for (int i = 0; i < n; i++) { a[i] = sc.nextInt(); result ^= a[i]; }
        System.out.println("Odd-occurring element: " + result);
    }
}
