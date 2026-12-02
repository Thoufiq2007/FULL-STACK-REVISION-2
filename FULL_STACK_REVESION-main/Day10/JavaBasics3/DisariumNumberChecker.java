import java.util.Scanner;

public class DisariumNumberChecker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a non-negative number: ");
        int n = sc.nextInt(), temp = n, count = 0, sum = 0;
        if (n < 0) { System.out.println("Not a Disarium number"); return; }
        do { count++; temp /= 10; } while (temp > 0);
        temp = n;
        int[] digits = new int[count];
        for (int i = count - 1; i >= 0; i--) { digits[i] = temp % 10; temp /= 10; }
        for (int i = 0; i < count; i++) sum += (int) Math.pow(digits[i], i + 1);
        System.out.println(sum == n ? "Disarium number" : "Not a Disarium number");
    }
}
