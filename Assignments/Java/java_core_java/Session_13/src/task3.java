

public class task3 {

    // Age validation method
    static void validateAge(int age) throws Exception {

        if (age < 17 || age > 60) {
            throw new Exception("Age must be 17 to 60");
        }
    }

    public static void main(String[] args) {

        PgRoom room = new PgRoom(101, 2);

        // Allot 3 beds
        for (int i = 1; i <= 3; i++) {

            try {
                System.out.println("Allotting bed " + i);
                room.allotBed();
            }
            catch (IllegalStateException e) {
                System.out.println(e.getMessage());
            }
        }

        // Application entries
        String[] applications = {
            "101:16",
            "102:21",
            "abc:19",
            "103:61",
            "102:two",
            "104:20"
        };

        System.out.println("\n===== Applications =====");

        for (int i = 0; i < applications.length; i++) {

            try {

                String[] parts = applications[i].split(":");

                int roomNo = Integer.parseInt(parts[0]);
                int age = Integer.parseInt(parts[1]);

                System.out.println("Room: " + roomNo + ", Age: " + age);

                // Validate age
                try {
                    validateAge(age);
                    System.out.println("Age accepted");
                }
                catch (Exception e) {
                    System.out.println(e.getMessage());
                }

            }
            catch (NumberFormatException e) {

                System.out.println("Skipped bad entry: " + applications[i]);

            }
        }
    }
}
