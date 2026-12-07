import java.util.Scanner;

class Employee {
    int employeeId;
    String name;
    String department;

    Employee(int employeeId, String name, String department) {
        this.employeeId = employeeId;
        this.name = name;
        this.department = department;
    }

    void displayDetails() {
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Name: " + name);
        System.out.println("Department: " + department);
    }
}

class TeachingStaff extends Employee {
    String subject;
    int teachingHours;

    TeachingStaff(int id, String name, String dept, String subject, int hours) {
        super(id, name, dept);
        this.subject = subject;
        this.teachingHours = hours;
    }

    double calculateSalary() {
        return teachingHours * 500;
    }

    void displayDetails() {
        System.out.println("\n----- Teaching Staff Details -----");
        super.displayDetails();
        System.out.println("Subject: " + subject);
        System.out.println("Teaching Hours: " + teachingHours);
        System.out.println("Salary: " + calculateSalary());
    }
}

class NonTeachingStaff extends Employee {
    String jobRole;
    int workingHours;

    NonTeachingStaff(int id, String name, String dept, String role, int hours) {
        super(id, name, dept);
        this.jobRole = role;
        this.workingHours = hours;
    }

    double calculateSalary() {
        return workingHours * 300;
    }

    void displayDetails() {
        System.out.println("\n----- Non-Teaching Staff Details -----");
        super.displayDetails();
        System.out.println("Job Role: " + jobRole);
        System.out.println("Working Hours: " + workingHours);
        System.out.println("Salary: " + calculateSalary());
    }
}

public class W3T12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("1. Teaching Staff");
        System.out.println("2. Non-Teaching Staff");
        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Employee ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Department: ");
        String dept = sc.nextLine();

        if (choice == 1) {
            System.out.print("Enter Subject: ");
            String subject = sc.nextLine();

            System.out.print("Enter Teaching Hours: ");
            int hours = sc.nextInt();

            TeachingStaff t = new TeachingStaff(id, name, dept, subject, hours);
            t.displayDetails();

        } else if (choice == 2) {
            System.out.print("Enter Job Role: ");
            String role = sc.nextLine();

            System.out.print("Enter Working Hours: ");
            int hours = sc.nextInt();

            NonTeachingStaff n = new NonTeachingStaff(id, name, dept, role, hours);
            n.displayDetails();

        } else {
            System.out.println("Invalid Choice");
        }

        sc.close();
    }
}
