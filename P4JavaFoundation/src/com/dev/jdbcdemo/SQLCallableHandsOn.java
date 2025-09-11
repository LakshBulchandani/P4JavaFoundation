package com.dev.jdbcdemo;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Properties;

public class SQLCallableHandsOn {
	public static void main(String[] args) throws Exception {
		
		InputStream input = new FileInputStream("mysql.properties");
		Properties prop = new Properties();
		prop.load(input);
		try {
			
			BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
			Class.forName(prop.getProperty("jdbc.driverClassName"));
			Connection con = DriverManager.getConnection(prop.getProperty("jdbc.url"),prop.getProperty("jdbc.username"),prop.getProperty("jdbc.password"));
			
			String sql = "{CALL insertProduct(?,?,?,?,?,?)}";
			CallableStatement cs = con.prepareCall(sql);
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
				
				cs.setString(1, pid);
				cs.setString(2, pName);
				cs.setString(3, cName);
				cs.setDouble(4, price);
				cs.setDate(5, dop);
				cs.setString(6, loc);
				cs.execute();
				System.out.println("Record Inserted from PLSQL Procedure");
			}
			
			sql = "{CALL updateProduct(?,?)}";
			cs = con.prepareCall(sql);
			System.out.println("Enter product id");
			String pid = br.readLine();
			System.out.println("Enter new Price");
			double price = Double.parseDouble(br.readLine());
			cs.setString(1, pid);
			cs.setDouble(2, price);
			cs.execute();
			System.out.println("Record Updated from PLSQL Procedure");
			
			sql = "{CALL deleteProduct(?)}";
			cs = con.prepareCall(sql);
			System.out.println("Enter product id");
			pid = br.readLine();
			cs.setString(1, pid);
			cs.execute();
			System.out.println("Record Deleted from PLSQL Procedure");
			
			sql = "{CALL readProduct()}";
			cs = con.prepareCall(sql);
			ResultSet rs = cs.executeQuery();
			System.out.println("Reading Data from Table product");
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
