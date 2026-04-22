package lax.pari.web.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

import lax.pari.web.model.Data;
public class DataDAO {
	
	String url="jdbc:mysql://localhost:3306/su1";
	String username="root";
	String password="laxGOVIND@23";
	
	public Data getdata(int id) {
		
		Data d=new Data();

		
		try {
			
			Class.forName("com.mysql.jdbc.Driver");
			
			Connection con = DriverManager.getConnection(url,username, password);
			
			Statement st = con.createStatement();
			ResultSet rs=st.executeQuery("select * from techies where id="+id);
			if(rs.next()) {
				d.setId(rs.getInt("id"));
				d.setName(rs.getString("name"));
				d.setTech(rs.getString("tech"));
			}
		}
		catch(Exception e) {
			System.out.println(e);
		}
		
		return d;
	}
	
	public boolean postdata(int id, String name, String tech) {

	    try {
	        Class.forName("com.mysql.cj.jdbc.Driver");

	        Connection con = DriverManager.getConnection(url, username, password);

	        Statement st = con.createStatement();

	        String query = "insert into techies values (" + id + ", '" + name + "', '" + tech + "')";

	        int rows = st.executeUpdate(query);

	        return rows > 0;

	    } catch (Exception e) {
	        System.out.println(e);
	    }

	    return false;
	}

}
