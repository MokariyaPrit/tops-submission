package session_1;

import java.beans.Statement;
import java.sql.Driver;
import java.sql.DriverManager;
import java.util.Enumeration;

import com.sun.jdi.connect.spi.Connection;

public class JdbcLayersCheck {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 System.out.println("DriverManager: " + DriverManager.class.getName());
	        System.out.println("Connection: " + Connection.class.getName());
	        System.out.println("Statement: " + Statement.class.getName());

	        Enumeration<Driver> drivers = DriverManager.getDrivers();

	        int count = 0;

	        while (drivers.hasMoreElements()) {
	            drivers.nextElement();
	            count++;
	        }

	        System.out.println("Registered drivers: " + count);
	}

}

//output
//DriverManager: java.sql.DriverManager
//Connection: com.sun.jdi.connect.spi.Connection
//Statement: java.beans.Statement
//Registered drivers: 0
