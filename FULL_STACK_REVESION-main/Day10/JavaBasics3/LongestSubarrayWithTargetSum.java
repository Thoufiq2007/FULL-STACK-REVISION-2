import java.util.Scanner;

public class LongestSubarrayWithTargetSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter array size: ");
        int n = sc.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();
        System.out.print("Enter target sum: ");
        long target = sc.nextLong();
        java.util.HashMap<Long, Integer> first = new java.util.HashMap<>();
        first.put(0L, -1);
        long sum = 0;
        int best = 0, bestStart = -1;
        for (int i = 0; i < n; i++) {
            sum += a[i];
            if (first.containsKey(sum - target)) {
                int len = i - first.get(sum - target);
                if (len > best) { best = len; bestStart = first.get(sum - target) + 1; }
            }
            first.putIfAbsent(sum, i);
        }
        if (best == 0) System.out.println("No subarray found");
        else {
            System.out.println("Length: " + best);
            System.out.print("Subarray: ");
            for (int i = bestStart; i < bestStart + best; i++) System.out.print(a[i] + " ");
        }
    }
}
