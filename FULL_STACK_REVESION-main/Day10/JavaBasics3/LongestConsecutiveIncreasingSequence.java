import java.util.Scanner;

public class LongestConsecutiveIncreasingSequence {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter array size: ");
        int n = sc.nextInt();
        if (n <= 0) { System.out.println("Invalid size."); return; }
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();
        int bestStart = 0, bestLength = 1, start = 0, length = 1;
        for (int i = 1; i < n; i++) {
            if (a[i] == a[i - 1] + 1) length++;
            else { start = i; length = 1; }
            if (length > bestLength) { bestLength = length; bestStart = start; }
        }
        System.out.println("Length: " + bestLength);
        for (int i = bestStart; i < bestStart + bestLength; i++) System.out.print(a[i] + " ");
        System.out.println();
    }
}
