
import java.util.Scanner;
public class ArrayElements {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println("First: " + arr[0]);
        System.out.println("Middle: " + arr[n / 2]);
        System.out.println("Last: " + arr[n - 1]);
    }
}
