import java.util.ArrayList;
import java.util.List;

public class UseCase3RoomInventory {

    public static void main(String[] args) {

        System.out.println("====================================");
        System.out.println("           BOOK MY STAY APP");
        System.out.println("     Hotel Booking Management System");
        System.out.println("             Version 3.0");
        System.out.println("====================================");

        List<Room> rooms = new ArrayList<>();

        rooms.add(new SingleRoom(5));
        rooms.add(new DoubleRoom(3));
        rooms.add(new SuiteRoom(2));

        System.out.println("\nRoom Inventory:\n");

        for (Room room : rooms) {
            room.displayRoomDetails();
        }
    }
}