import java.util.Scanner;

public class KeithNumberChecker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a positive number: ");
        int n = sc.nextInt();
        if (n < 10) { System.out.println("Not a Keith number"); return; }
        int temp = n, count = 0;
        while (temp > 0) { count++; temp /= 10; }
        int[] terms = new int[count];
        temp = n;
        for (int i = count - 1; i >= 0; i--) { terms[i] = temp % 10; temp /= 10; }
        int next = 0;
        while (next < n) {
            next = 0;
            for (int v : terms) next += v;
            if (next == n) { System.out.println("Keith number"); return; }
            for (int i = 0; i < count - 1; i++) terms[i] = terms[i + 1];
            terms[count - 1] = next;
        }
        System.out.println("Not a Keith number");
    }
}
