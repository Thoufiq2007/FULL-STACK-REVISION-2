import java.util.Scanner;

public class StudentResultMenu {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter marks in 5 subjects (0-100): ");
        int a = sc.nextInt(), b = sc.nextInt(), c = sc.nextInt(), d = sc.nextInt(), e = sc.nextInt();
        if (a < 0 || b < 0 || c < 0 || d < 0 || e < 0 || a > 100 || b > 100 || c > 100 || d > 100 || e > 100) {
            System.out.println("Invalid marks."); return;
        }
        int total = a + b + c + d + e;
        double avg = total / 5.0;
        System.out.println("1.Total 2.Average 3.Grade");
        System.out.print("Select option: ");
        switch (sc.nextInt()) {
            case 1: System.out.println("Total: " + total); break;
            case 2: System.out.printf("Average: %.2f%n", avg); break;
            case 3:
                if (avg >= 90) System.out.println("Grade: A");
                else if (avg >= 75) System.out.println("Grade: B");
                else if (avg >= 60) System.out.println("Grade: C");
                else if (avg >= 40) System.out.println("Grade: D");
                else System.out.println("Grade: Fail");
                break;
            default: System.out.println("Invalid option");
        }
    }
}
