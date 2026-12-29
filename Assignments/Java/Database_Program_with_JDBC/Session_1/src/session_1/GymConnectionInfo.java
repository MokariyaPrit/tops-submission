package session_1;

public class GymConnectionInfo {
    public static String buildUrl(String host, int port, String dbName) {

        return "jdbc:mysql://" + host + ":" + port + "/" + dbName;
    }
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String url1=buildUrl("localhost",3306,"gym_db");
		String url2 = buildUrl("127.0.0.1", 3307, "gym_test");

		
		System.out.println("First JDBC URL:" +url1);
		System.out.println("Second JDBC URL:" +url2);
		
	}

}
