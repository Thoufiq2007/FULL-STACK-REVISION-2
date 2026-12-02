import java.util.Scanner;

public class SmithNumberChecker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a positive number: ");
        int n = sc.nextInt();
        if (n <= 1) { System.out.println("Not a Smith number"); return; }
        int original = n, digitSum = 0, factorSum = 0, temp = n;
        while (temp > 0) { digitSum += temp % 10; temp /= 10; }
        for (int p = 2; p <= n / p; p++) {
            while (n % p == 0) {
                int x = p;
                while (x > 0) { factorSum += x % 10; x /= 10; }
                n /= p;
            }
        }
        if (n > 1) { int x = n; while (x > 0) { factorSum += x % 10; x /= 10; } }
        System.out.println(original != 1 && factorSum == digitSum ? "Smith number" : "Not a Smith number");
    }
}
