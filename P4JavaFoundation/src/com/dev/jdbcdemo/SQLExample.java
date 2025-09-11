package com.dev.jdbcdemo;

import java.sql.*;

public class SQLExample {
	private static String driverName = "com.mysql.cj.jdbc.Driver";
	private static String url = "jdbc:mysql://localhost:3306/pl_data";
	private static String username = "root";
	private static String password = "userAdmin";
	static String teamData[][] = new String[20][27];
	public static void main(String[] args) {
		try { 
			//Class.forName(driverName);
			Connection con = DriverManager.getConnection(url,username,password);
			Statement stmt = con.createStatement();
			ResultSet rs = stmt.executeQuery("SELECT * FROM standardstats");
			int i = 0;
			while(rs.next()) {
				for(int j = 1; j <= rs.getMetaData().getColumnCount();j++) {
					teamData[i][j - 1] = rs.getString(j);
				}
				System.out.println();
				i++;
			}
		}catch(Exception e) {
			e.printStackTrace();
		};
		
		for(String[] team:teamData) {
			for(String data:team)
				System.out.print(data + " ");
			System.out.println();
		}
		
	}
	
}
