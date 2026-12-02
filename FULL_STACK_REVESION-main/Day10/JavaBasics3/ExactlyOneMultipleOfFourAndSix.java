import java.util.Scanner;

public class ExactlyOneMultipleOfFourAndSix {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        boolean four = n % 4 == 0, six = n % 6 == 0;
        System.out.println(four ^ six ? "Multiple of exactly one of 4 and 6" : "Does not satisfy the condition");
    }
}
