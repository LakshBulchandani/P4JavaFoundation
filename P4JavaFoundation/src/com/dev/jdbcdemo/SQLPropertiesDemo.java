package com.dev.jdbcdemo;

import java.io.FileInputStream;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Properties;
import java.util.Scanner;

public class SQLPropertiesDemo {
	
	public static void main(String[] args) throws Exception {
		InputStream input = new FileInputStream("mysql.properties");
		Properties prop = new Properties();
		prop.load(input);
		try { 
			Class.forName(prop.getProperty("jdbc.driverClassName"));
			Connection con = DriverManager.getConnection(prop.getProperty("jdbc.url"),prop.getProperty("jdbc.username"),prop.getProperty("jdbc.password"));
			Statement stmt = con.createStatement();
			ResultSet rs = stmt.executeQuery("SELECT * FROM emp.emp");
			while(rs.next()) {
				System.out.println(rs.getInt(1)+ " "+ rs.getString(2)+" "+rs.getInt(3));
			}
			
			Scanner sc = new Scanner(System.in);
			System.out.println("Enter eid");
			int eid = sc.nextInt();
			System.out.println("Enter ename");
			String ename = sc.next();
			System.out.println("Enter salary");
			int sal = sc.nextInt();
			
			PreparedStatement ps = con.prepareStatement("INSERT INTO emp VALUES(?,?,?)");
			ps.setInt(1, eid);
			ps.setString(2, ename);
			ps.setInt(3, sal);
			
			int c = ps.executeUpdate();
			System.out.println(c+" record inserted");
			
			PreparedStatement ps2 = con.prepareStatement("UPDATE emp SET ename=? WHERE eid=?");
			ps2.setInt(2, eid);
			ps2.setString(1, ename);

			c = ps2.executeUpdate();
			System.out.println(c+" record updated");
			
			PreparedStatement ps1 = con.prepareStatement("DELETE FROM emp WHERE eid=?");
			ps1.setInt(1, eid);
			
			c = ps1.executeUpdate();
			System.out.println(c+" record deleted");
			
		}catch(Exception e) {
			e.printStackTrace();
		};
		
	}
}
