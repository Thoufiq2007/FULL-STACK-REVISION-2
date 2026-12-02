import java.util.Scanner;

public class AttendancePercentage {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter classes attended and conducted: ");
        int attended = sc.nextInt(), conducted = sc.nextInt();
        if (attended < 0 || conducted <= 0 || attended > conducted) System.out.println("Invalid input.");
        else System.out.printf("Attendance: %.2f%%%n", attended * 100.0 / conducted);
    }
}
