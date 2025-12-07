package serviceImpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import controller.Connector;
import model.Encap;
import services.Interfa;

public class Impl implements Interfa {
Scanner sc=new Scanner(System.in);

	private static final String CREATE_QUERY = "create table student(id int primary key ,name varchar(67), ten varchar(78) ,twel varchar(68),grade varchar(78),"
			+ "username varchar(79), passwod varchar(78))";
	
	private static final String UPDATE_QUERY = "insert into student(id,name,ten ,twel,grade, username ,passwod)"
			+ "values(?,?,?,?,?,?,?)";

	private static final String DELET_ID = "delete from student where id = ? ";

	private static final String READ_QUERYID = "select * from student where id = ? ";
	private static final String GET_ALL_USER = "select * from student";

	private static final String DROP_TABLE =         "DROP TABLE IF EXISTS student";


			

	@Override
	public void create() {

		try {
			Connection reqcon = Connector.reqConnection();
			Statement stmt = reqcon.createStatement();
	        stmt.execute(DROP_TABLE);

         boolean res = stmt.execute(CREATE_QUERY);
          System.out.println("created table");
			
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	@Override
	public void update() {

	    try {
	        Connection reqcon = Connector.reqConnection();
	        PreparedStatement pstmt = reqcon.prepareStatement(UPDATE_QUERY);

	        // ------- SAFE ID INPUT -------
	        int id;
	        while (true) {
	            System.out.println("Enter id:");

	            if (sc.hasNextInt()) {
	                id = sc.nextInt();
	                sc.nextLine(); // clear newline
	                break;
	            } else {
	                System.out.println("Invalid ID! Please enter a number.");
	                sc.next(); // clear wrong input
	            }
	        }

	        // ------- VALIDATED STRING INPUTS -------
	        String name = getValidString("Enter name:");
	        String ten = getValidString("Enter tenth mark:");
	        String twel = getValidString("Enter twelth mark:");
	        String grade = getValidString("Enter grade:");
	        String username = getValidString("Enter username:");
	        String password = getValidString("Enter password:");

	        // ------- SET PARAMETERS -------
	        pstmt.setInt(1, id);
	        pstmt.setString(2, name);
	        pstmt.setString(3, ten);
	        pstmt.setString(4, twel);
	        pstmt.setString(5, grade);
	        pstmt.setString(6, username);
	        pstmt.setString(7, password);

	        int up = pstmt.executeUpdate();
	        System.out.println(up + " record updated");

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}

	@Override
	public void delete(int id) {

		try {
			Connection reqcon = Connector.reqConnection();
			PreparedStatement stmt = reqcon.prepareStatement(DELET_ID);
			
			stmt.setInt(1, id);
			
			int res = stmt.executeUpdate();
			System.out.println(res);
			
			
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

	@Override
	public void read(int id) {

		try {
			Connection reqcon = Connector.reqConnection();
			 PreparedStatement stmt = reqcon.prepareStatement(READ_QUERYID);
			 stmt.setInt(1, id);
			 ResultSet res = stmt.executeQuery();
			while(res.next()) {
				System.out.println("id :"+ res.getInt("id"));
				System.out.println("name: "+res.getString("name"));
				System.out.println("10 th :"+res.getString("ten"));
				System.out.println("12 th :"+res.getString("twel"));
				System.out.println("grade :"+res.getString("grade"));
			}
			
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		
	}

	@Override
	public List<Encap> readAll() {
		
		List<Encap> list =new  ArrayList<Encap>();

		try {
			Connection req = Connector.reqConnection();
			  Statement stmt = req.createStatement();
			ResultSet res = stmt.executeQuery(GET_ALL_USER);
			
			while(res.next()) {
				int id = res.getInt(1);
				String name = res.getString(2);
				String ten = res.getString(3);
				String twel = res.getString(4);
				String grade = res.getString(5);
				String username = res.getString(6);
				String password = res.getString(7);
				
			   Encap encap = new Encap(id, name, ten, twel, grade, username, password);
			   list.add(encap);
			}
			
			
			
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		

		return list;
	}

	private String getValidString(String message) {
	    while (true) {
	        System.out.println(message);
	        String input = sc.nextLine().trim();

	        if (input.isEmpty()) {
	            System.out.println("Error: value cannot be empty!");
	            continue;
	        }

	        // Check if only digits
	        if (input.matches("[0-9]+")) {
	            System.out.println("Error: value cannot be only numbers!");
	            continue;
	        }

	        // Check if only special characters
	        if (input.matches("[^a-zA-Z0-9]+")) {
	            System.out.println("Error: invalid characters!");
	            continue;
	        }

	        return input;  // valid value
	    }
	}


}
