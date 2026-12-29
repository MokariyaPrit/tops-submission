import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;


public class GymConnectionInfo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			String url="jdbc:mysql://localhost:3306/gym_db";
			final String username="admin";
			final String password="";

			Connection con=DriverManager.getConnection(
					url,username,password);
		System.out.println("DataBase Connected to "+ url );
		con.close();
		System.out.println("Connection Closed..!");
		}catch(SQLException e) {
			System.out.println(e.getMessage());
		
		}
		
	}

}
