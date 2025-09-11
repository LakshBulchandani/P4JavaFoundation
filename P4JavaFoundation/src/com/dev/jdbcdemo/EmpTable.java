package com.dev.jdbcdemo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Scanner;

public class EmpTable {
	private static String driverName = "com.mysql.cj.jdbc.Driver";
	private static String url = "jdbc:mysql://localhost:3306/emp";
	private static String username = "root";
	private static String password = "userAdmin";
	public static void main(String[] args) {
		try { 
			//Class.forName(driverName);
			Connection con = DriverManager.getConnection(url,username,password);
			/*Statement stmt = con.createStatement();
			ResultSet rs = stmt.executeQuery("SELECT * FROM emp");
			while(rs.next()) {
				System.out.println(rs.getInt(1)+ " "+ rs.getString(2)+" "+rs.getInt(3));
			}*/
			
			Scanner sc = new Scanner(System.in);
			System.out.println("Enter eid");
			int eid = sc.nextInt();
			//System.out.println("Enter ename");
			//String ename = sc.next();
			//System.out.println("Enter salary");
			//int sal = sc.nextInt();
			
			/*PreparedStatement ps = con.prepareStatement("INSERT INTO emp VALUES(?,?,?)");
			ps.setInt(1, eid);
			ps.setString(2, ename);
			ps.setInt(3, sal);*/
			
			//int c = ps.executeUpdate();
			//System.out.println(c+" record inserted");
			
			/*PreparedStatement ps = con.prepareStatement("UPDATE emp SET ename=? WHERE eid=?");
			ps.setInt(2, eid);
			ps.setString(1, ename);

			int c = ps.executeUpdate();
			System.out.println(c+" record updated");*/
			
			PreparedStatement ps = con.prepareStatement("DELETE FROM emp WHERE eid=?");
			ps.setInt(1, eid);
			
			int c = ps.executeUpdate();
			System.out.println(c+" record deleted");
			
			//int c = stmt.executeUpdate("INSERT INTO emp VALUES ('"+eid+"','"+ename+"','"+sal+"')");
			//System.out.println(c+" record inserted");
			
			//int c = stmt.executeUpdate("UPDATE emp SET ename='"+ename+"' WHERE eid= '"+eid+"'");
			//System.out.println(c+" record updated");
			
			//int c = stmt.executeUpdate("DELETE FROM emp WHERE eid= '"+eid+"'");
			//System.out.println(c+" record deleted");
			
			
			
		}catch(Exception e) {
			e.printStackTrace();
		};
		
	}
}
