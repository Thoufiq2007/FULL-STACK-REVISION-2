
import java.util.Scanner;

public class Diagonal {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter matrix size: ");
        int n = sc.nextInt();

        int[][] a = new int[n][n];

        System.out.println("Enter matrix elements:");

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                a[i][j] = sc.nextInt();
            }
        }

        int primary = 0;
        int secondary = 0;

        for (int i = 0; i < n; i++) {
            primary = primary + a[i][i];
            secondary = secondary + a[i][n - 1 - i];
        }

        System.out.println("Primary Diagonal Sum: " + primary);
        System.out.println("Secondary Diagonal Sum: " + secondary);

        if (primary > secondary) {
            System.out.println("Primary Diagonal is Larger");
        } else if (secondary > primary) {
            System.out.println("Secondary Diagonal is Larger");
        } else {
            System.out.println("Both Diagonal Sums are Equal");
        }

        sc.close();
    }
}
