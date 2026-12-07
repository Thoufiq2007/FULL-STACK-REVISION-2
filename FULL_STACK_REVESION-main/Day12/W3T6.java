
import java.util.Scanner;

class Movie {
    String movieName;
    double ticketPrice;
    int availableSeats;
    int bookedSeats;

    Movie(String movieName, double ticketPrice, int availableSeats) {
        this.movieName = movieName;
        this.ticketPrice = ticketPrice;
        this.availableSeats = availableSeats;
        this.bookedSeats = 0;
    }

    void bookTickets(int tickets) {
        if (tickets <= 0) {
            System.out.println("Invalid ticket count");
        } else if (tickets <= availableSeats) {
            bookedSeats += tickets;
            availableSeats -= tickets;
            System.out.println("Tickets booked successfully!");
            System.out.println("Total Amount: " + (tickets * ticketPrice));
        } else {
            System.out.println("Booking failed! Not enough seats available.");
        }
    }

    void cancelTickets(int tickets) {
        if (tickets <= 0) {
            System.out.println("Invalid ticket count");
        } else if (tickets <= bookedSeats) {
            bookedSeats -= tickets;
            availableSeats += tickets;
            System.out.println("Tickets cancelled successfully!");
        } else {
            System.out.println("Cancellation failed! Invalid number of tickets.");
        }
    }

    void displaySeats() {
        System.out.println("\n----- Movie Details -----");
        System.out.println("Movie Name: " + movieName);
        System.out.println("Ticket Price: " + ticketPrice);
        System.out.println("Available Seats: " + availableSeats);
        System.out.println("Booked Seats: " + bookedSeats);
    }
}

public class W3T6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Movie Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Ticket Price: ");
        double price = sc.nextDouble();

        System.out.print("Enter Total Seats: ");
        int seats = sc.nextInt();

        Movie movie = new Movie(name, price, seats);

        int choice;

        do {
            System.out.println("\n1. Book Tickets");
            System.out.println("2. Cancel Tickets");
            System.out.println("3. Display Available Seats");
            System.out.println("4. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter number of tickets: ");
                    int book = sc.nextInt();
                    movie.bookTickets(book);
                    break;

                case 2:
                    System.out.print("Enter number of tickets to cancel: ");
                    int cancel = sc.nextInt();
                    movie.cancelTickets(cancel);
                    break;

                case 3:
                    movie.displaySeats();
                    break;

                case 4:
                    System.out.println("Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice");
            }

        } while (choice != 4);

        sc.close();
    }
}
