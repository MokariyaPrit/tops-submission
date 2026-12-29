import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Task_2 {
	
	static boolean tryConnect(String url,String user,String password) {
		 Connection con=null;
		 try {
			 con=DriverManager.getConnection(url,user,password);
			 System.out.println("Connected Sucessfully..!");
			 
			 return true;
		 }catch(SQLException e) {
			 System.out.println("Error: " + e.getMessage()
             + " | SQL State: " + e.getSQLState()
             + " | Error Code: " + e.getErrorCode());
			 
			 return false;
		 }finally {
			 if(con!=null)
			 {
				 try {
					 con.close();
					 System.out.println("Connection Closed..!!");
				 }catch(SQLException e) {
					 System.out.println("Close Error:" +e.getMessage());
				 }
			 }
		 }
	 }
	public static void main(String[] args) {
		String url = GymTest.buildUrl("localhost", 3306, "gym_db");

		String user = GymTest.USER;

		String password = GymTest.PASSWORD;

        // 1. Correct details
        System.out.println("Test 1: Correct Details");
        tryConnect(url, user, password);

        // 2. Wrong password
        System.out.println("\nTest 2: Wrong Password");
        tryConnect(url, user, "wrongpassword");

     // Test 3: Wrong Database Name
        System.out.println("\nTest 3: Wrong Database");

        String wrongUrl = GymTest.buildUrl("localhost", 3306, "gym_dbx");

        tryConnect(wrongUrl, user, password);
	}
}
