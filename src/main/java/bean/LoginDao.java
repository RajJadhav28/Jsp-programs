package bean;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class LoginDao {
	public static boolean validate(User bean) {
		boolean status=false;
		try {
			Connection con=Connectionprovider.getCon();
			PreparedStatement ps=con.prepareStatement("select * from user4 where email=? and pass=?");
			ps.setString(1, bean.getEmail());
			ps.setString(2, bean.getPass());
			
			ResultSet rs=ps.executeQuery();
			int i=0;
			while(rs.next()) {
				i++;
			}
			if(i>0)
				status=true;
			
		}catch(Exception e) {}
		return status;
	}

}
