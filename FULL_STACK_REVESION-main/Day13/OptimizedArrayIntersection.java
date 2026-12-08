import java.util.*;
public class OptimizedArrayIntersection {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        Set<Integer> values = new HashSet<>();
        for (int i = 0; i < n; i++) values.add(sc.nextInt());
        int m = sc.nextInt();
        Set<Integer> printed = new HashSet<>();
        for (int i = 0; i < m; i++) {
            int x = sc.nextInt();
            if (values.contains(x) && printed.add(x)) System.out.print(x + " ");
        }
    }
}
