import java.util.Scanner;

public class MinimumCurrencyNotes {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter amount in rupees: ");
        int amount = sc.nextInt();
        if (amount < 0) System.out.println("Invalid amount.");
        else {
            int[] notes = {500, 200, 100, 50, 20, 10, 5, 2, 1};
            for (int note : notes) {
                int count = amount / note;
                if (count > 0) System.out.println("₹" + note + " : " + count);
                amount %= note;
            }
        }
    }
}
