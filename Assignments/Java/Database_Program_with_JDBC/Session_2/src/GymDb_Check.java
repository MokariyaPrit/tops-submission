import java.sql.Connection;
import java.sql.SQLException;

public class GymDb_Check {
	 public static void main(String[] args) throws SQLException {

		 Connection con=GymDb.getConnection();
		 System.out.println(con.getCatalog());
		 System.out.println(con.isValid(2));
		 con.close();
		 System.out.println(con.isClosed());
	 }
}
