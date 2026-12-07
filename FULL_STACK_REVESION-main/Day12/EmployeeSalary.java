import java.util.Scanner;
public class EmployeeSalary {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter monthly salary: ");
        double salary = sc.nextDouble();
        System.out.print("Enter total working days: ");
        int workingDays = sc.nextInt();
        System.out.print("Enter attended days: ");
        int attendedDays = sc.nextInt();
        if (workingDays <= 0 || attendedDays < 0 || attendedDays > workingDays) {
            System.out.println("Invalid attendance details");
        } 
        else {
            double perDaySalary = salary / workingDays;
            double payableSalary = perDaySalary * attendedDays;
            System.out.println("Monthly Salary: Rs. " + salary);
            System.out.println("Working Days: " + workingDays);
            System.out.println("Attended Days: " + attendedDays);
            System.out.println("Per Day Salary: Rs. " + perDaySalary);
            System.out.println("Payable Salary: Rs. " + payableSalary);
        }
        sc.close();
    }
}