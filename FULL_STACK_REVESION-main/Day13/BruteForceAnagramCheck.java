import java.util.Scanner;
public class BruteForceAnagramCheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String a = sc.next(), b = sc.next();
        if (a.length() != b.length()) {
            System.out.println("Not Anagrams");
            return;
        }
        boolean[] used = new boolean[b.length()];
        boolean same = true;
        for (int i = 0; i < a.length(); i++) {
            boolean found = false;
            for (int j = 0; j < b.length(); j++) {
                if (!used[j] && a.charAt(i) == b.charAt(j)) {
                    used[j] = true;
                    found = true;
                    break;
                }
            }
            if (!found) {
                same = false;
                break;
            }
        }
        System.out.println(same ? "Anagrams" : "Not Anagrams");
    }
}
