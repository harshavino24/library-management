package in.kce.book.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;


public class DBUtil {

	public static Connection getConnection() {
	    try {
	        Class.forName("oracle.jdbc.driver.OracleDriver");

	        String url = "jdbc:oracle:thin:@127.0.0.1:1521:XE";
	        String user = "Harshavino";
	        String pass = "harsha1234";


	        return DriverManager.getConnection(url, user, pass);

	    } catch (Exception e) {
	        e.printStackTrace();   // DO NOT REMOVE
	        throw new RuntimeException(e); // IMPORTANT
	    }
	}

}

