import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class GymDb {
	  public static Connection getConnection() throws SQLException {

	        String url = GymTest.buildUrl(
	                "localhost", 3306, "gym_db");

	        return DriverManager.getConnection(
	                url,
	                GymTest.USER,
	                GymTest.PASSWORD
	        );
	    }
}
