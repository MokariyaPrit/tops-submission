
package PgAllotment;

public class PgRoom {

    int roomNo;
    int capacity;
    int occupied;

    PgRoom(int roomNo, int capacity) {
        this.roomNo = roomNo;
        this.capacity = capacity;
        this.occupied = 0;
    }

    void allotBed() throws RoomFullException {

        if (occupied >= capacity) {
            throw new RoomFullException(roomNo);
        }

        occupied++;

        System.out.println("Bed allotted successfully!");
    }
}
