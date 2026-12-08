import java.util.Scanner;
public class BruteForceRemoveDuplicateCharacters {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        String result = "";
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            boolean found = false;
            for (int j = 0; j < result.length(); j++)
                if (result.charAt(j) == c) found = true;
            if (!found) result += c;
        }
        System.out.println(result);
    }
}
