package jdbc;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Updatedata {

	public static void main(String[] args) throws SQLException {

		String course = "BCA";
		Double marks = 34000.0;
		int id = 225;
		
		
		
		 Connection  con= DBConnection.getConnect(); 
		 PreparedStatement ps	= con.prepareStatement("update students set course=?,marks=? where id=?");

		 ps.setString(1, course);
		 ps.setDouble(2, marks);
		 ps.setInt(3, id);
		 
		 int i = ps.executeUpdate();

		 if(i>0) {
			 System.out.println(" Update data successfully...! ");
		 } else {
			 System.out.println(" Failed...! ");
		 }
	}

}