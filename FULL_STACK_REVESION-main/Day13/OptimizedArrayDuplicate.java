import java.util.*;
public class OptimizedArrayDuplicate {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] a = new int[n];
        Set<Integer> seen = new HashSet<>();
        boolean found = false;
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
            if (!seen.add(a[i])) found = true;
        }
        System.out.println(found ? "Duplicates Found" : "No Duplicates");
    }
}
