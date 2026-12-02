import java.util.Scanner;

public class AtmPinVerification {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int correctPin = 1234, attempts = 0;
        while (attempts < 3) {
            System.out.print("Enter ATM PIN: ");
            int pin = sc.nextInt();
            if (pin == correctPin) { System.out.println("PIN verified. Access granted."); break; }
            attempts++;
            System.out.println("Incorrect PIN. Attempts left: " + (3 - attempts));
        }
        if (attempts == 3) System.out.println("Card blocked due to three failed attempts.");
    }
}
