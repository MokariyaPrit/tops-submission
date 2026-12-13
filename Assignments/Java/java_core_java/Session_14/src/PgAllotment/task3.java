
package PgAllotment;

public class task3{

    // Validate age
    static void validateAge(int age) throws InvalidAgeException {

        if (age < 17 || age > 60) {
            throw new InvalidAgeException(age);
        }
    }

    public static void main(String[] args) {

        // Create rooms
        PgRoom room1 = new PgRoom(101, 2);
        PgRoom room2 = new PgRoom(102, 1);

        // 8 applications
        String[] applications = {
            "101:21",
            "102:25",
            "101:19",
            "101:22",
            "102:16",
            "abc:20",
            "102",
            "102:30"
        };

        // Counters
        int allotted = 0;
        int fullRoom = 0;
        int invalidAge = 0;
        int badNumber = 0;
        int missingAge = 0;
        int otherErrors = 0;

        // Process applications
        for (int i = 0; i < applications.length; i++) {

            System.out.println("\nApplication " + (i + 1));

            try {

                String[] parts = applications[i].split(":");

                int roomNo = Integer.parseInt(parts[0]);
                int age = Integer.parseInt(parts[1]);

                validateAge(age);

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

                selectedRoom.allotBed();

                allotted++;

            }
            catch (RoomFullException e) {

                System.out.println(e.getMessage());
                fullRoom++;

            }
            catch (InvalidAgeException e) {

                System.out.println(
                    "Age " + e.getAge() + " is not allowed (17 to 60)"
                );

                invalidAge++;

            }
            catch (NumberFormatException e) {

                System.out.println(
                    "Skipped bad entry: " + applications[i]
                );

                badNumber++;

            }
            catch (ArrayIndexOutOfBoundsException e) {

                System.out.println(
                    "Missing age: " + applications[i]
                );

                missingAge++;

            }
            catch (Exception e) {

                System.out.println("Other error: " + e.getMessage());
                otherErrors++;

            }
            finally {

                System.out.println(
                    "Application " + (i + 1) + " processed"
                );

            }
        }

        // Final report
        System.out.println("\n======= FINAL REPORT =======");

        System.out.println("Allotted: " + allotted);
        System.out.println("Room Full: " + fullRoom);
        System.out.println("Invalid Age: " + invalidAge);
        System.out.println("Bad Number: " + badNumber);
        System.out.println("Missing Age: " + missingAge);
        System.out.println("Other Errors: " + otherErrors);

        System.out.println("----------------------------");
        System.out.println("Total Applications: " + applications.length);
        System.out.println("Total Rejected: " +
            (fullRoom + invalidAge + badNumber + missingAge + otherErrors));

    }
}

/*
EXPECTED OUTPUT:

Application 1
Bed allotted successfully!
Application 1 processed

Application 2
Bed allotted successfully!
Application 2 processed

Application 3
Bed allotted successfully!
Application 3 processed

Application 4
Room 101 is full
Application 4 processed

Application 5
Age 16 is not allowed (17 to 60)
Application 5 processed

Application 6
Skipped bad entry: abc:20
Application 6 processed

Application 7
Missing age: 102
Application 7 processed

Application 8
Room 102 is full
Application 8 processed

======= FINAL REPORT =======
Allotted: 3
Room Full: 2
Invalid Age: 1
Bad Number: 1
Missing Age: 1
Other Errors: 0
----------------------------
Total Applications: 8
Total Rejected: 5

*/
