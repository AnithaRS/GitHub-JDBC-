package controller;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Connector {

	
	private static final String URL = "jdbc:mysql://localhost:3306/servletcurd";
	private static final String USER = "root";
	private static final String PSWD = "admin";
	static Connection con=null;
	

	public static Connection reqConnection() throws ClassNotFoundException ,SQLException {
		
		Class.forName("com.mysql.cj.jdbc.Driver");
		 con = DriverManager.getConnection(URL, USER, PSWD);
		
		return con;
	}
	
	
}
