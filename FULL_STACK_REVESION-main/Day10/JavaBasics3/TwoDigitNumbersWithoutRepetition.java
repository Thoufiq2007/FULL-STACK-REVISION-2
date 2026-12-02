import java.util.Scanner;

public class TwoDigitNumbersWithoutRepetition {
    public static void main(String[] args) {
        int[] digits = {1, 2, 3};
        for (int a : digits) for (int b : digits) if (a != b) System.out.println(a * 10 + b);
    }
}
