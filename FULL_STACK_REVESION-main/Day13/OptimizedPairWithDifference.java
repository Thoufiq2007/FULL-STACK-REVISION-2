import java.util.*;
public class OptimizedPairWithDifference {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        Set<Integer> values = new HashSet<>();
        for (int i = 0; i < n; i++) values.add(sc.nextInt());
        int k = sc.nextInt();
        boolean found = false;
        for (int x : values) if (values.contains(x + k) || values.contains(x - k)) found = true;
        System.out.println(found ? "Pair Found" : "Pair Not Found");
    }
}
