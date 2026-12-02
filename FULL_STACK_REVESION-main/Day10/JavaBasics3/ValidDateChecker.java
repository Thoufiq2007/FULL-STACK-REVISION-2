import java.util.Scanner;

public class ValidDateChecker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter day, month and year: ");
        int day = sc.nextInt(), month = sc.nextInt(), year = sc.nextInt();
        boolean leap = year % 400 == 0 || (year % 4 == 0 && year % 100 != 0);
        int[] days = {0,31,leap ? 29 : 28,31,30,31,30,31,31,30,31,30,31};
        if (year > 0 && month >= 1 && month <= 12 && day >= 1 && day <= days[month]) System.out.println("Valid date");
        else System.out.println("Invalid date");
    }
}
