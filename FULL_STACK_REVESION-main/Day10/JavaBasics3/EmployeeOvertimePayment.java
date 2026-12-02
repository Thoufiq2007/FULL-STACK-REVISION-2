import java.util.Scanner;

public class EmployeeOvertimePayment {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter total hours worked and overtime rate per hour: ");
        double hours = sc.nextDouble(), rate = sc.nextDouble();
        if (hours < 0 || rate < 0) System.out.println("Invalid input.");
        else {
            double overtime = Math.max(0, hours - 40);
            System.out.printf("Overtime hours: %.2f%nOvertime payment: %.2f%n", overtime, overtime * rate);
        }
    }
}
