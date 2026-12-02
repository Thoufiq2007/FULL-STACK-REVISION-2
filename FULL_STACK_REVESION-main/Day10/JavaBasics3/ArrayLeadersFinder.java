import java.util.Scanner;

public class ArrayLeadersFinder {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter array size: ");
        int n = sc.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();
        int max = Integer.MIN_VALUE;
        String result = "";
        for (int i = n - 1; i >= 0; i--) if (a[i] > max) { result = a[i] + " " + result; max = a[i]; }
        System.out.println("Leaders: " + result);
    }
}
