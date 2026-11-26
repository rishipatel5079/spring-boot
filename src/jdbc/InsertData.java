package jdbc;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
public class InsertData {
	 public static void main(String[] args) throws Exception {

	        System.out.println("JDBC Example...!");

	        Connection con = DriverManager.getConnection(
	                "jdbc:mysql://localhost:3306/aitr",
	                "root",
	                "aitr"
	        );

	        System.out.println("Connection Established");

	        PreparedStatement ps = con.prepareStatement(
	                "INSERT INTO students VALUES (217, 'ayush', 19, 'M.Tech', 96.4, 'ayush@gmail.com')"
	        );

	        int rows = ps.executeUpdate();

	        System.out.println(rows + " row inserted successfully.");

	        ps.close();
	        con.close();
	    }
	
}
