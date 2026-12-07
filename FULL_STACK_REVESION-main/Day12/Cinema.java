
import java.util.Scanner;

public class Cinema {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter movie type (2D/3D/IMAX): ");
        String movie = sc.next();

        System.out.print("Enter seat (silver/gold/platinum): ");
        String seat = sc.next();

        System.out.print("Enter number of tickets: ");
        int tickets = sc.nextInt();

        double moviePrice = 0;
        double seatPrice = 0;

        switch (movie.toUpperCase()) {
            case "2D":
                moviePrice = 150;
                break;

            case "3D":
                moviePrice = 250;
                break;

            case "IMAX":
                moviePrice = 350;
                break;

            default:
                System.out.println("Invalid Movie Type");
                sc.close();
                return;
        }

        switch (seat.toLowerCase()) {
            case "silver":
                seatPrice = 0;
                break;

            case "gold":
                seatPrice = 100;
                break;

            case "platinum":
                seatPrice = 200;
                break;

            default:
                System.out.println("Invalid Seat Category");
                sc.close();
                return;
        }

        double total = (moviePrice + seatPrice) * tickets;

        if (tickets > 5) {
            total = total - total * 0.10;
        }

        System.out.println("Total Ticket Cost: Rs. " + total);

        sc.close();
    }
}
