
package PgAllotment;

public class task1{

    public static void main(String[] args) {

        PgRoom room = new PgRoom(101, 2);

        for (int i = 1; i <= 3; i++) {

            try {

                System.out.println("Allotting bed " + i);

                room.allotBed();

            }
            catch (RoomFullException e) {

                System.out.println(e.getMessage());

            }
        }
    }
}
