import java.util.Scanner;

public class NumberToWordsDigitByDigit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a non-negative number: ");
        long n = sc.nextLong();
        String[] words = {"Zero","One","Two","Three","Four","Five","Six","Seven","Eight","Nine"};
        if (n < 0) System.out.println("Enter a non-negative number.");
        else {
            long divisor = 1, temp = n;
            while (temp >= 10) { divisor *= 10; temp /= 10; }
            do {
                int digit = (int) (n / divisor);
                System.out.print(words[digit] + " ");
                n %= divisor;
                divisor /= 10;
            } while (divisor > 0);
            System.out.println();
        }
    }
}
