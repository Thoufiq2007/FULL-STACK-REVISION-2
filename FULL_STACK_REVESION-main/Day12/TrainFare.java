import java.util.Scanner;
public class TrainFare {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter passenger age: ");
        int age = sc.nextInt();
        System.out.print("Enter distance in km: ");
        double distance = sc.nextDouble();
        System.out.println("Select Class:");
        System.out.println("1. General");
        System.out.println("2. Sleeper");
        System.out.println("3. AC");
        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();
        double rate = 0;
        if (age < 0 || distance <= 0) {
            System.out.println("Invalid passenger details");
        }
        else {
            if (choice == 1) {
                rate = 1;
            }
            else if (choice == 2) {
                rate = 2;
            }
            else if (choice == 3) {
                rate = 4;
            }
            else {
                System.out.println("Invalid class selection");
                sc.close();
                return;
            }
            double fare = distance * rate;
            if (age < 5) {
                fare = 0;
            }
            else if (age >= 60) {
                fare = fare - (fare * 0.20);
            }
            System.out.println("\n----- TRAIN TICKET -----");
            System.out.println("Passenger Age: " + age);
            System.out.println("Distance: " + distance + " km");
            System.out.println("Ticket Fare: Rs. " + fare);
        }
        sc.close();
    }
}