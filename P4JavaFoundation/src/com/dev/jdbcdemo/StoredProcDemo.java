package com.dev.jdbcdemo;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Scanner;

public class StoredProcDemo {
	private static String driverName = "com.mysql.cj.jdbc.Driver";
	private static String url = "jdbc:mysql://localhost:3306/emp";
	private static String username = "root";
	private static String password = "userAdmin";
	public static void main(String[] args) {
		try { 
			//Class.forName(driverName);
			Connection con = DriverManager.getConnection(url,username,password);
			String sql = "{CALL insertTest(?,?,?)}";
			CallableStatement cs = con.prepareCall(sql);
			cs.setInt(1, 789);
			cs.setString(2, "Yadav");
			cs.setInt(3, 54003);
			cs.execute();
			System.out.println("Record Inserted from PLSQL Procedure");

			sql = "{CALL updateTest(?,?)}";
			cs = con.prepareCall(sql);
			cs.setInt(1, 444);
			cs.setString(2, "Micheal");
			cs.execute();
			System.out.println("Record Updated from PLSQL Procedure");
			
			sql = "{CALL deleteTest(?)}";
			cs = con.prepareCall(sql);
			cs.setInt(1, 789);
			cs.execute();
			System.out.println("Record Deleted from PLSQL Procedure");
			
			sql = "{CALL readTest()}";
			cs = con.prepareCall(sql);
			ResultSet rs = cs.executeQuery();
			while(rs.next()) {
				System.out.println(rs.getInt(1)+ " "+ rs.getString(2)+" "+rs.getInt(3));
			}
			
			
		}catch(Exception e) {
			e.printStackTrace();
		};
		
	}
}
