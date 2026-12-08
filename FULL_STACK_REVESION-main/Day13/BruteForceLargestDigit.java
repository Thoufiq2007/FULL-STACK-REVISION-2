import java.util.Scanner;
public class BruteForceLargestDigit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        int[] digits = new int[s.length()];
        int count = 0;
        for (int i = 0; i < s.length(); i++) {
            if (Character.isDigit(s.charAt(i))) digits[count++] = s.charAt(i) - '0';
        }
        int largest = 0;
        for (int i = 0; i < count; i++) {
            if (digits[i] > largest) largest = digits[i];
        }
        System.out.println(largest);
    }
}
