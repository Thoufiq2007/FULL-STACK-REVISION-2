import java.util.Scanner;

public class TotalSecondsCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter days, hours and minutes: ");
        long days = sc.nextLong(), hours = sc.nextLong(), minutes = sc.nextLong();
        if (days < 0 || hours < 0 || minutes < 0) System.out.println("Invalid input.");
        else System.out.println("Total seconds: " + (days * 86400L + hours * 3600L + minutes * 60L));
    }
}
