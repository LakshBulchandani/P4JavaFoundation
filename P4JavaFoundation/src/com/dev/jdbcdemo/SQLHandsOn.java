package com.dev.jdbcdemo;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class SQLHandsOn {
	private static String driverName = "com.mysql.cj.jdbc.Driver";
	private static String url = "jdbc:mysql://localhost:3306/emp";
	private static String username = "root";
	private static String password = "userAdmin";
	
	public static void main(String[] args) {
		try {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		Connection con = DriverManager.getConnection(url, username, password);
		Statement stmt = con.createStatement();
		//int c = 0;
		int c = stmt.executeUpdate("CREATE TABLE product(product_id varchar(6), product_name varchar(45), customer_name varchar(45),"
				+ " price double, dop datetime, location varchar(45))");
		System.out.println(c + " Table Created");
		
		PreparedStatement ps = con.prepareStatement("INSERT INTO product VALUES(?,?,?,?,?,?)");
		
		for(int i = 0; i < 5; i++) {
			
			String pid = "";
			for(int j = 1; j <= 6; j++)
				pid = pid + (int)(Math.random()*10);
			
			System.out.println("Enter Product Name");
			String pName = br.readLine();
			System.out.println("Enter Customer Name");
			String cName = br.readLine();
			System.out.println("Enter Price");
			double price = Double.parseDouble(br.readLine());
			System.out.println("Enter Date of Purchase");
			String dateofP = br.readLine();
			java.util.Date date = new java.util.Date(dateofP);
			java.sql.Date dop = new java.sql.Date(date.getTime());
			System.out.println("Enter location");
			String loc = br.readLine();
			
			ps.setString(1, pid);
			ps.setString(2, pName);
			ps.setString(3, cName);
			ps.setDouble(4, price);
			ps.setDate(5, dop);
			ps.setString(6, loc);
			
			c = ps.executeUpdate();
			System.out.println(c+" record inserted");
		}
		
		PreparedStatement ps1 = con.prepareStatement("UPDATE product SET price=? WHERE product_id=?");
		System.out.println("Enter product id");
		String pid = br.readLine();
		System.out.println("Enter new Price");
		double price = Double.parseDouble(br.readLine());
		
		ps1.setString(2, pid);
		ps1.setDouble(1, price);
		
		c = ps1.executeUpdate();
		System.out.println(c+" record updated");
		
		System.out.println("Enter product id to be deleted");
		pid = br.readLine();
		
		c = stmt.executeUpdate("DELETE FROM product WHERE product_id= '"+pid+"'");
		System.out.println(c+" record deleted");
		
		ResultSet rs = stmt.executeQuery("SELECT * FROM product");
		while(rs.next()) {
			System.out.println(rs.getString(1)+ " "+ rs.getString(2)+" "+rs.getString(3)+" "+rs.getDouble(4)
			+" "+rs.getDate(5)+" "+rs.getString(6));
		}
		}
		catch(Exception e) {
			e.printStackTrace();
		}
	}
}
