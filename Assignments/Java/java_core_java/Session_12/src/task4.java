
public class task4 {

    public static void main(String[] args) {

        String[] username = {
            "darshna", "rahul", "priya",
            "amit", "neha", "jay"
        };

        String[] password = {
            "abc123", "password123", "admin@123",
            "Hello123", "Java@2026", "welcome"
        };

        // Sort usernames alphabetically
        for (int i = 0; i < username.length - 1; i++) {

            for (int j = 0; j < username.length - 1 - i; j++) {

                if (username[j].compareTo(username[j + 1]) > 0) {

                    String temp = username[j];
                    username[j] = username[j + 1];
                    username[j + 1] = temp;

                    String tempPass = password[j];
                    password[j] = password[j + 1];
                    password[j + 1] = tempPass;
                }
            }
        }

        // Build password report
        StringBuilder report = new StringBuilder();

        for (int i = 0; i < username.length; i++) {

            String name = username[i].substring(0, 1).toUpperCase()
                          + username[i].substring(1);

            String pass = password[i];

            if (pass.length() < 8 || pass.length() > 16) {
                report.append(name).append(" : Rejected - Invalid length\n");
            }
            else if (pass.equals("password123") ||
                     pass.equals("admin@123")) {
                report.append(name).append(" : Rejected - Weak password\n");
            }
            else {

                boolean upper = false;
                boolean digit = false;
                boolean special = false;

                for (int j = 0; j < pass.length(); j++) {

                    char ch = pass.charAt(j);

                    if (Character.isUpperCase(ch))
                        upper = true;

                    if (Character.isDigit(ch))
                        digit = true;

                    if (!Character.isLetterOrDigit(ch))
                        special = true;
                }

                int count = 0;

                if (upper) count++;
                if (digit) count++;
                if (special) count++;

                if (count <= 1) {
                    report.append(name).append(" : Accepted - Weak\n");
                }
                else if (count == 2) {
                    report.append(name).append(" : Accepted - Medium\n");
                }
                else {
                    report.append(name).append(" : Accepted - Strong\n");
                }
            }
        }

        System.out.println(report);

        // Timing test

        long startTime, endTime;

        // 1. Using String
        String stringReport = "";

        startTime = System.nanoTime();

        for (int i = 1; i <= 3000; i++) {
            stringReport += "Report line " + i + "\n";
        }

        endTime = System.nanoTime();

        double stringTime = (endTime - startTime) / 1000000.0;


        // 2. Using StringBuilder
        StringBuilder builderReport = new StringBuilder();

        startTime = System.nanoTime();

        for (int i = 1; i <= 3000; i++) {
            builderReport.append("Report line ").append(i).append("\n");
        }

        endTime = System.nanoTime();

        double builderTime = (endTime - startTime) / 1000000.0;


        // 3. Using StringBuffer
        StringBuffer bufferReport = new StringBuffer();

        startTime = System.nanoTime();

        for (int i = 1; i <= 3000; i++) {
            bufferReport.append("Report line ").append(i).append("\n");
        }

        endTime = System.nanoTime();

        double bufferTime = (endTime - startTime) / 1000000.0;


        // Print timings
        System.out.println("String time: " + stringTime + " ms");
        System.out.println("StringBuilder time: " + builderTime + " ms");
        System.out.println("StringBuffer time: " + bufferTime + " ms");

    }
}

/*
One sample run (milliseconds):

String time: 45.066177 ms
StringBuilder time: 1.424453 ms
StringBuffer time: 0.922049 ms

Note: Actual timings vary between runs and computers.
*/

