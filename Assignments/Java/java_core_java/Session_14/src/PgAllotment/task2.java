
package PgAllotment;

public class task2 {

    // Validate age
    static void validateAge(int age) throws InvalidAgeException {

        if (age < 17 || age > 60) {

            throw new InvalidAgeException(age);

        }
    }

    public static void main(String[] args) {

        String[] applications = {
            "101:16",
            "102:21",
            "103:61"
        };

        for (int i = 0; i < applications.length; i++) {

            try {

                String[] parts = applications[i].split(":");

                int roomNo = Integer.parseInt(parts[0]);
                int age = Integer.parseInt(parts[1]);

                validateAge(age);

                System.out.println("Room: " + roomNo + ", Age: " + age);
                System.out.println("Age accepted");

            }
            catch (NumberFormatException e) {

                System.out.println("Invalid number");

            }
            catch (InvalidAgeException e) {

                System.out.println(
                    "Age " + e.getAge() + " is not allowed (17 to 60)"
                );

            }
        }
    }
}
