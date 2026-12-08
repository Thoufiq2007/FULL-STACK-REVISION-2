import java.util.*;
public class OptimizedFirstRepeating {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] a = new int[n];
        Map<Integer, Integer> freq = new HashMap<>();
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
            freq.put(a[i], freq.getOrDefault(a[i], 0) + 1);
        }
        int answer = -1;
        for (int x : a) {
            if (freq.get(x) > 1) {
                answer = x;
                break;
            }
        }
        System.out.println(answer == -1 ? "No repeating element" : answer);
    }
}
