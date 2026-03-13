import java.util.LinkedList;
import java.util.Queue;

/**
 * BookingRequestQueue
 *
 * Manages incoming booking requests in FIFO order.
 * Requests are stored but not processed at this stage.
 */
class BookingRequestQueue {

    private Queue<Reservation> bookingQueue;

    public BookingRequestQueue() {
        bookingQueue = new LinkedList<>();
    }

    /**
     * Adds a booking request to the queue.
     */
    public void addRequest(Reservation reservation) {

        bookingQueue.add(reservation);

        System.out.println("Booking request added:");
        reservation.displayReservation();
    }

    /**
     * Displays all queued booking requests.
     */
    public void displayQueue() {

        System.out.println("\nCurrent Booking Queue:\n");

        for (Reservation r : bookingQueue) {
            r.displayReservation();
        }
    }

    /**
     * Returns the queue for processing in allocation service.
     */
    public Queue<Reservation> getQueue() {
        return bookingQueue;
    }
}