import java.util.Scanner;
public class ElectricityAnalyzer {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int total = 0;
        int highest = 0;
        int highestMonth = 0;

        for (int i = 1; i <= 6; i++) {
            System.out.print("Enter electricity units for month " + i + ": ");
            int units = sc.nextInt();

            total = total + units;

            if (i == 1 || units > highest) {
                highest = units;
                highestMonth = i;
            }
        }

        double average = total / 6.0;

        System.out.println("\n----- ELECTRICITY REPORT -----");
        System.out.println("Total Consumption: " + total + " units");
        System.out.println("Average Consumption: " + average + " units");
        System.out.println("Highest Consumption: " + highest + " units");
        System.out.println("Highest Consumption Month: " + highestMonth);

        sc.close();
    }
}