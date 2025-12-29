package Utility;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
public class DataStore {
	private static final String url="jdbc:mysql://localhost:3306/librarydb";
	private static final String uname="root";
	private static final String pass="manikandan@7970";
	
	public static Connection getConnection() throws SQLException
	{
		return DriverManager.getConnection(url, uname, pass);
	}
	
	
}
