
import java.util.Scanner;

class DeliveryEmployee {
    int employeeId;
    String name;
    double baseSalary;

    DeliveryEmployee(int employeeId, String name, double baseSalary) {
        this.employeeId = employeeId;
        this.name = name;
        this.baseSalary = baseSalary;
    }

    double calculateSalary() {
        return baseSalary;
    }

    void displayReport() {
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Name: " + name);
        System.out.println("Base Salary: " + baseSalary);
        System.out.println("Final Salary: " + calculateSalary());
    }
}

class FullTimeDeliveryEmployee extends DeliveryEmployee {
    double allowance;

    FullTimeDeliveryEmployee(int employeeId, String name,
                             double baseSalary, double allowance) {
        super(employeeId, name, baseSalary);
        this.allowance = allowance;
    }

    @Override
    double calculateSalary() {
        return baseSalary + allowance;
    }

    @Override
    void displayReport() {
        System.out.println("\n--- Full Time Employee ---");
        super.displayReport();
        System.out.println("Fixed Allowance: " + allowance);
    }
}

class PartTimeDeliveryEmployee extends DeliveryEmployee {
    int deliveries;
    double paymentPerDelivery;

    PartTimeDeliveryEmployee(int employeeId, String name,
                             double baseSalary, int deliveries,
                             double paymentPerDelivery) {
        super(employeeId, name, baseSalary);
        this.deliveries = deliveries;
        this.paymentPerDelivery = paymentPerDelivery;
    }

    @Override
    double calculateSalary() {
        return baseSalary + (deliveries * paymentPerDelivery);
    }

    @Override
    void displayReport() {
        System.out.println("\n--- Part Time Employee ---");
        super.displayReport();
        System.out.println("Deliveries Completed: " + deliveries);
        System.out.println("Payment Per Delivery: " + paymentPerDelivery);
    }
}

public class W3T16 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("1. Full Time Employee");
        System.out.println("2. Part Time Employee");
        System.out.print("Enter employee type: ");
        int choice = sc.nextInt();

        System.out.print("Enter Employee ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Employee Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Base Salary: ");
        double salary = sc.nextDouble();

        if (salary < 0) {
            System.out.println("Invalid salary");
            sc.close();
            return;
        }

        DeliveryEmployee employee;

        if (choice == 1) {
            System.out.print("Enter Fixed Allowance: ");
            double allowance = sc.nextDouble();

            if (allowance < 0) {
                System.out.println("Invalid allowance");
                sc.close();
                return;
            }

            employee = new FullTimeDeliveryEmployee(
                id, name, salary, allowance
            );

        } else if (choice == 2) {
            System.out.print("Enter Deliveries Completed: ");
            int deliveries = sc.nextInt();

            System.out.print("Enter Payment Per Delivery: ");
            double payment = sc.nextDouble();

            if (deliveries < 0 || payment < 0) {
                System.out.println("Invalid delivery details");
                sc.close();
                return;
            }

            employee = new PartTimeDeliveryEmployee(
                id, name, salary, deliveries, payment
            );

        } else {
            System.out.println("Invalid employee type");
            sc.close();
            return;
        }

        System.out.println("\n===== SALARY REPORT =====");
        employee.displayReport();

        sc.close();
    }
}
