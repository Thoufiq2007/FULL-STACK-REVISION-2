
public class LoopTracing {
    public static void main(String[] args) {
        int x = 1;

        for (int i = 1; i <= 5; i++) {
            x = x * 2;
        }

        System.out.println(x);
    }
}
