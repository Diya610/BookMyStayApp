class RoomSearchService {

    private RoomInventory inventory;

    public RoomSearchService(RoomInventory inventory) {
        this.inventory = inventory;
    }

    public void searchAvailableRooms() {

        System.out.println("\nAvailable Rooms:\n");

        String[] roomTypes = {"Single Room", "Double Room", "Suite Room"};

        for (String roomType : roomTypes) {

            int availability = inventory.getAvailability(roomType);

            if (availability > 0) {

                Room room;

                if (roomType.equals("Single Room")) {
                    room = new SingleRoom(availability);
                } else if (roomType.equals("Double Room")) {
                    room = new DoubleRoom(availability);
                } else {
                    room = new SuiteRoom(availability);
                }

                room.displayRoomDetails();
            }
        }
    }
}