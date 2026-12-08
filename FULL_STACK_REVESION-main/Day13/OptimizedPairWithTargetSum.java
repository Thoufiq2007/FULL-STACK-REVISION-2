import java.util.*;
public class OptimizedPairWithTargetSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] a = new int[n];
        Set<Integer> seen = new HashSet<>();
        int target = 0;
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();
        target = sc.nextInt();
        for (int x : a) {
            int complement = target - x;
            if (seen.contains(complement)) {
                System.out.println(complement + " " + x);
                return;
            }
            seen.add(x);
        }
        System.out.println("Pair not found");
    }
}
