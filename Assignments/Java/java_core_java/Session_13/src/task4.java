

public class task4 {

    // Validate age
    static void validateAge(int age) throws Exception {

        if (age < 17 || age > 60) {
            throw new Exception("Age must be 17 to 60");
        }
    }

    public static void main(String[] args) {

        // Create two rooms
        PgRoom room1 = new PgRoom(101, 2);
        PgRoom room2 = new PgRoom(102, 1);

        // Seven applications
        String[] applications = {
            "101:21",
            "102:25",
            "101:19",
            "101:22",
            "abc:20",
            "102:16",
            "102:30"
        };

        int allotted = 0;
        int rejected = 0;

        for (int i = 0; i < applications.length; i++) {

            try {

                // Split application
                String[] parts = applications[i].split(":");

                int roomNo = Integer.parseInt(parts[0]);
                int age = Integer.parseInt(parts[1]);

                // Validate age
                validateAge(age);

                // Select room
                PgRoom selectedRoom;

                if (roomNo == 101) {
                    selectedRoom = room1;
                }
                else if (roomNo == 102) {
                    selectedRoom = room2;
                }
                else {
                    throw new Exception("Room not found");
                }

                // Allot bed
                selectedRoom.allotBed();

                allotted++;

            }
            catch (Exception e) {

                System.out.println(e.getMessage());

                rejected++;

            }
            finally {

                System.out.println(
                    "Application " + (i + 1) + " processed"
                );

            }
        }

        // Final totals
        System.out.println("\n===== Final Report =====");

        System.out.println("Total Allotted: " + allotted);
        System.out.println("Total Rejected: " + rejected);

    }
}

/*
OUTPUT:

Bed allotted successfully!
Application 1 processed
Bed allotted successfully!
Application 2 processed
Bed allotted successfully!
Application 3 processed
Room 101 is full
Application 4 processed
For input string: "abc"
Application 5 processed
Age must be 17 to 60
Application 6 processed
Room 102 is full
Application 7 processed

===== Final Report =====
Total Allotted: 3
Total Rejected: 4
*/
