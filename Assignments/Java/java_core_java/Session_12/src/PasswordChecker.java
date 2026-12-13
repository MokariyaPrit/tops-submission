
public class PasswordChecker {

    public static void main(String[] args) {

        String[] username = {
            "Darshna", "Rahul", "Priya",
            "Amit", "Neha", "Jay"
        };

        String[] password = {
            "abc123", "password123", "admin@123",
            "hello12345", "java@2026", "welcome"
        };

        for (int i = 0; i < username.length; i++) {

            if (password[i].length() < 8 || password[i].length() > 16) {
                System.out.println(username[i] + " : Rejected - Invalid length");
            }
            else if (password[i].equals("password123") ||
                     password[i].equals("admin@123")) {
                System.out.println(username[i] + " : Rejected - Weak password");
            }
            else {
                System.out.println(username[i] + " : Accepted");
            }
        }
    }
}
