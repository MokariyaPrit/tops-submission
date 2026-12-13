

public class PgRoom {

    int roomNo;
    int capacity;
    int occupied;

    PgRoom(int roomNo, int capacity) {
        this.roomNo = roomNo;
        this.capacity = capacity;
        this.occupied = 0;
    }

    void allotBed() {

        if (occupied >= capacity) {
            throw new IllegalStateException(
                "Room " + roomNo + " is full"
            );
        }

        occupied++;

        System.out.println("Bed allotted successfully!");
    }
}
