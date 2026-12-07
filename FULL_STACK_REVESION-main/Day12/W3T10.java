
import java.util.Scanner;

class EmployeeAccount {
    int employeeId;
    String username;
    private String password;
    String accessLevel;

    EmployeeAccount(int employeeId, String username, String password, String accessLevel) {
        this.employeeId = employeeId;
        this.username = username;
        this.password = password;
        this.accessLevel = accessLevel;
    }

    void updatePassword(String oldPassword, String newPassword) {
        if (password.equals(oldPassword)) {
            password = newPassword;
            System.out.println("Password Updated Successfully");
        } else {
            System.out.println("Incorrect Old Password");
        }
    }

    void displayDetails() {
        System.out.println("\n----- Employee Details -----");
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Username: " + username);
        System.out.println("Access Level: " + accessLevel);
    }
}

public class W3T10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Employee ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Username: ");
        String username = sc.nextLine();

        System.out.print("Enter Password: ");
        String password = sc.nextLine();

        System.out.print("Enter Access Level: ");
        String level = sc.nextLine();

        EmployeeAccount emp = new EmployeeAccount(id, username, password, level);

        emp.displayDetails();

        System.out.print("\nEnter Old Password: ");
        String oldPassword = sc.nextLine();

        System.out.print("Enter New Password: ");
        String newPassword = sc.nextLine();

        emp.updatePassword(oldPassword, newPassword);

        emp.displayDetails();

        sc.close();
    }
}
