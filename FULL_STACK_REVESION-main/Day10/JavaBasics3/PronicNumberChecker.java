import java.util.Scanner;

public class PronicNumberChecker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a non-negative number: ");
        int n = sc.nextInt(), i = 0;
        while (i * (i + 1) < n) i++;
        System.out.println(i * (i + 1) == n ? "Pronic number" : "Not a Pronic number");
    }
}
