import java.util.LinkedList;
import java.util.Queue;

class BookingRequestQueue {

    private Queue<Reservation> bookingQueue;

    public BookingRequestQueue() {
        bookingQueue = new LinkedList<>();
    }

    public void addRequest(Reservation reservation) {

        bookingQueue.add(reservation);

        System.out.println("Booking request added:");
        reservation.displayReservation();
    }

    public void displayQueue() {

        System.out.println("\nCurrent Booking Queue:\n");

        for (Reservation r : bookingQueue) {
            r.displayReservation();
        }
    }
}