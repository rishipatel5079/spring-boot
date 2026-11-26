package jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

	private static Connection con;
	
	private DBConnection() {}
	
	public static Connection getConnect(){
		
		String url = "jdbc:mysql://localhost:3306/aitr";
		String username = "root";
		String pass = "aitr";
		
		try {
				if(con==null) {
					con = DriverManager.getConnection(url, username, pass);
				}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		   
		return con;
	}
}