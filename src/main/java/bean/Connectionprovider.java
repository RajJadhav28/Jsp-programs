package bean;
import java.sql.*;

public class Connectionprovider {
	static Connection con=null;
	static {
		try {
			Class.forName("com.mysql.jdbc.Driver");
			con=DriverManager.getConnection("jdbc:mysql://localhost:3306/raj1","root","admin369");
		}catch(Exception e) {}
	}
	public static Connection getCon() {
		return con;
	}
}
