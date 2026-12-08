import java.util.Scanner;
public class OptimizedAnagramCheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String a = sc.next(), b = sc.next();
        if (a.length() != b.length()) {
            System.out.println("Not Anagrams");
            return;
        }
        int[] freq = new int[Character.MAX_VALUE + 1];
        for (int i = 0; i < a.length(); i++) {
            freq[a.charAt(i)]++;
            freq[b.charAt(i)]--;
        }
        for (int x : freq) {
            if (x != 0) {
                System.out.println("Not Anagrams");
                return;
            }
        }
        System.out.println("Anagrams");
    }
}
