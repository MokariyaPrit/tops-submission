

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class BackupOrder {

    public static void main(String[] args) {

        FileInputStream fis = null;
        FileOutputStream fos = null;
        final String filepath="C:\\Users\\mokar\\OneDrive\\Documents\\Desktop\\darshna\\TOPS\\In Progress Submission\\java_core_java\\Session_15\\src\\tiffin_orders.txt";
        final String filepath1="C:\\Users\\mokar\\OneDrive\\Documents\\Desktop\\darshna\\TOPS\\In Progress Submission\\java_core_java\\Session_15\\src\\tiffin_backup.txt";
        try {
            fis = new FileInputStream(filepath);
            fos = new FileOutputStream(filepath1);

            int data;

            while ((data = fis.read()) != -1) {
                fos.write(data);
            }

            System.out.println("Backup created successfully!");

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());

        } finally {

            try {
                if (fis != null) {
                    fis.close();
                }

                if (fos != null) {
                    fos.close();
                }

                System.out.println("Files closed successfully.");

            } catch (IOException e) {
                System.out.println("Error closing files: " + e.getMessage());
            }
        }
    }
}
