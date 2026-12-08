import java.util.Scanner;
public class OptimizedNumberPalindrome {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int value = Math.abs(n);
        boolean palindrome = true;
        int divisor = 1;
        while (value / divisor >= 10) divisor *= 10;
        while (value > 0) {
            int first = value / divisor;
            int last = value % 10;
            if (first != last) {
                palindrome = false;
                break;
            }
            value = (value % divisor) / 10;
            divisor /= 100;
        }
        System.out.println(palindrome ? "Palindrome" : "Not Palindrome");
    }
}
