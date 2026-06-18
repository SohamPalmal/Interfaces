interface TicketBooking {
    void checkAvailability();
    void bookTicket(int seats);
    void cancelTicket(int seats);
}

class MovieTicketBooking implements TicketBooking {

    int availableSeats;

    MovieTicketBooking(int availableSeats) {
        this.availableSeats = availableSeats;
    }

    public void checkAvailability() {
        System.out.println("Available Seats: " + availableSeats);
    }

    public void bookTicket(int seats) {
        if (seats > 0 && seats <= availableSeats) {
            availableSeats -= seats;
            System.out.println(seats + " ticket(s) booked successfully.");
        } else {
            System.out.println("Booking failed. Not enough seats available.");
        }
    }

    public void cancelTicket(int seats) {
        if (seats > 0) {
            availableSeats += seats;
            System.out.println(seats + " ticket(s) cancelled successfully.");
        } else {
            System.out.println("Enter a valid number of tickets.");
        }
    }
}

public class TicketSystem {
    public static void main(String[] args) {

        TicketBooking t = new MovieTicketBooking(100);

        t.checkAvailability();

        t.bookTicket(5);
        t.checkAvailability();

        t.bookTicket(20);
        t.checkAvailability();

        t.cancelTicket(3);
        t.checkAvailability();

        t.bookTicket(200);

        t.cancelTicket(-2);
    }
}