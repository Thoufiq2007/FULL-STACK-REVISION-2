import java.util.Scanner;

public class DataUsageConverter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter megabytes and kilobytes: ");
        double mb = sc.nextDouble(), kb = sc.nextDouble();
        if (mb < 0 || kb < 0) System.out.println("Invalid input.");
        else System.out.printf("Total data: %.6f GB%n", (mb + kb / 1024.0) / 1024.0);
    }
}
