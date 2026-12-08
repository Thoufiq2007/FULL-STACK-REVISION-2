import java.util.Scanner;

public class CheckPositiveArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];
        boolean positive = true;

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();

            if (arr[i] <= 0) {
                positive = false;
            }
        }

        if (positive) {
            System.out.println("All elements are positive");
        } else {
            System.out.println("All elements are not positive");
        }
    }
}