import java.util.Scanner;
public class BruteForceArmstrongNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        String s = Integer.toString(Math.abs(n));
        int[] digits = new int[s.length()];
        for (int i = 0; i < s.length(); i++) digits[i] = s.charAt(i) - '0';
        int sum = 0;
        for (int digit : digits) sum += (int) Math.pow(digit, digits.length);
        System.out.println(n >= 0 && sum == n ? "Armstrong" : "Not Armstrong");
    }
}
