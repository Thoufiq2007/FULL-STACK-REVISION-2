
import java.util.Scanner;

class Student {
    int studentId;
    String name;
    String department;
    int mark1, mark2, mark3;

    Student(int studentId, String name, String department,
            int mark1, int mark2, int mark3) {
        this.studentId = studentId;
        this.name = name;
        this.department = department;
        this.mark1 = mark1;
        this.mark2 = mark2;
        this.mark3 = mark3;
    }

    int calculateTotal() {
        return mark1 + mark2 + mark3;
    }

    double calculatePercentage() {
        return calculateTotal() / 3.0;
    }

    boolean isPass() {
        return mark1 >= 35 && mark2 >= 35 && mark3 >= 35;
    }

    void displayDetails() {
        System.out.println("\nStudent ID: " + studentId);
        System.out.println("Name: " + name);
        System.out.println("Department: " + department);
        System.out.println("Marks: " + mark1 + ", " + mark2 + ", " + mark3);
        System.out.println("Total Marks: " + calculateTotal());
        System.out.printf("Percentage: %.2f%%\n", calculatePercentage());
        System.out.println("Result: " + (isPass() ? "PASS" : "FAIL"));
    }
}

public class W3T3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();

        Student[] students = new Student[n];

        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter Student Details");

            System.out.print("Student ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Name: ");
            String name = sc.nextLine();

            System.out.print("Department: ");
            String department = sc.nextLine();

            System.out.print("Enter marks in three subjects: ");
            int m1 = sc.nextInt();
            int m2 = sc.nextInt();
            int m3 = sc.nextInt();

            students[i] = new Student(id, name, department, m1, m2, m3);
        }

        System.out.println("\n===== STUDENT ACADEMIC RESULTS =====");

        for (int i = 0; i < n; i++) {
            students[i].displayDetails();
        }

        sc.close();
    }
}
