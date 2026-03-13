abstract class Room {

    protected String roomType;
    protected int beds;
    protected int size;
    protected double price;
    protected int availability;

    public Room(String roomType, int beds, int size, double price, int availability) {
        this.roomType = roomType;
        this.beds = beds;
        this.size = size;
        this.price = price;
        this.availability = availability;
    }

    public void displayRoomDetails() {
        System.out.println("Room Type: " + roomType);
        System.out.println("Beds: " + beds);
        System.out.println("Room Size: " + size + " sq ft");
        System.out.println("Price per Night: $" + price);
        System.out.println("Available Rooms: " + availability);
        System.out.println();
    }
}