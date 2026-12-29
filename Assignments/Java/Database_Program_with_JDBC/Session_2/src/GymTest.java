
public class GymTest {

	
	    public static final String USER = "admin";
	    public static final String PASSWORD = "";

	    public static String buildUrl(String host, int port, String dbName) {

	        return "jdbc:mysql://" + host + ":" + port + "/" + dbName;
	    }
	}
