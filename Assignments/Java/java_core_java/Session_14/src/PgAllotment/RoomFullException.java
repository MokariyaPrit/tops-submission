
package PgAllotment;

public class RoomFullException extends Exception {
	public RoomFullException(int roomNo) {
	    super("Room " + roomNo + " is full");
	}
}
