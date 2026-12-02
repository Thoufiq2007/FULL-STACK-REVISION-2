import java.util.Scanner;

public class ElectionEligibilityChecker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter age: ");
        int age = sc.nextInt();
        if (age < 0) System.out.println("Invalid age.");
        else {
            System.out.println(age >= 18 ? "Eligible to vote" : "Not eligible to vote");
            System.out.println(age >= 25 ? "Eligible to contest in an election" : "Not eligible to contest in an election");
        }
    }
}
