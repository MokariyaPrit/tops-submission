
public class task2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

        String[] username = {
            "Darshna", "Rahul", "Priya",
            "Amit", "Neha", "Jay"
        };

        String[] password = {
            "abc123", "password123", "admin@123",
            "Hello123", "Java@2026", "welcome"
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

                boolean upper = false;
                boolean digit = false;
                boolean special = false;

                for (int j = 0; j < password[i].length(); j++) {

                    char ch = password[i].charAt(j);

                    if (Character.isUpperCase(ch)) {
                        upper = true;
                    }

                    if (Character.isDigit(ch)) {
                        digit = true;
                    }

                    if (!Character.isLetterOrDigit(ch)) {
                        special = true;
                    }
                }

                int count = 0;

                if (upper) count++;
                if (digit) count++;
                if (special) count++;

                if (count <= 1) {
                    System.out.println(username[i] + " : Accepted - Weak");
                }
                else if (count == 2) {
                    System.out.println(username[i] + " : Accepted - Medium");
                }
                else {
                    System.out.println(username[i] + " : Accepted - Strong");
                }
            }
        }

	}

}
