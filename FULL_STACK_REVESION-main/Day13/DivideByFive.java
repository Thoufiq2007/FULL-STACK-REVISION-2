import java.util.Scanner;

public class DivideByFive {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int count = 0;

        while (n > 0) {
            n = n / 5;
            count++;
        }

        System.out.println("Number of Divisions: " + count);
    }
}