import java.util.Scanner;

public class WorkingHoursCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter login hour and minute: ");
        int inH = sc.nextInt(), inM = sc.nextInt();
        System.out.print("Enter logout hour and minute: ");
        int outH = sc.nextInt(), outM = sc.nextInt();
        int start = inH * 60 + inM, end = outH * 60 + outM;
        if (inH < 0 || inH > 23 || outH < 0 || outH > 23 || inM < 0 || inM > 59 || outM < 0 || outM > 59 || end < start) {
            System.out.println("Invalid time or logout is earlier than login.");
        } else {
            int total = end - start;
            System.out.println("Working time: " + total / 60 + " hours " + total % 60 + " minutes");
        }
    }
}
