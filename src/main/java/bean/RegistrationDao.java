package bean;
import java.sql.*;

public class RegistrationDao {
	public static int register(User u){  
		int status=0;  
		try{  
		Connection con=Connectionprovider.getCon();  
		PreparedStatement ps=con.prepareStatement("insert into user4 values(?,?,?)");  
		ps.setString(1,u.getName());
		ps.setString(2,u.getEmail());
		ps.setString(3,u.getPass());
		status=ps.executeUpdate();
		}catch(Exception e){}
		return status;
		}
}
