
import java.util.Scanner;

class Employee {
    int empId;
    String name;
    double basicSalary;
    String department;

    Employee(int empId, String name, double basicSalary, String department) {
        this.empId = empId;
        this.name = name;
        this.basicSalary = basicSalary;
        this.department = department;
    }

    void displaySalaryReport() {
        double hra = basicSalary * 0.20;
        double da = basicSalary * 0.10;
        double grossSalary = basicSalary + hra + da;

        double deductions = grossSalary * 0.05;
        double netSalary = grossSalary - deductions;

        System.out.println("\n----- Employee Salary Report -----");
        System.out.println("Employee ID: " + empId);
        System.out.println("Name: " + name);
        System.out.println("Department: " + department);
        System.out.println("Basic Salary: " + basicSalary);
        System.out.println("HRA: " + hra);
        System.out.println("DA: " + da);
        System.out.println("Gross Salary: " + grossSalary);
        System.out.println("Deductions: " + deductions);
        System.out.println("Net Salary: " + netSalary);
    }
}

public class W3T4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of employees: ");
        int n = sc.nextInt();

        Employee[] employees = new Employee[n];

        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter Employee " + (i + 1) + " Details:");

            System.out.print("Employee ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Name: ");
            String name = sc.nextLine();

            System.out.print("Basic Salary: ");
            double salary = sc.nextDouble();
            sc.nextLine();

            System.out.print("Department: ");
            String department = sc.nextLine();

            employees[i] = new Employee(id, name, salary, department);
        }

        for (int i = 0; i < n; i++) {
            employees[i].displaySalaryReport();
        }

        sc.close();
    }
}
