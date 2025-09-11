package com.dev.jdbcdemo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionFactory {
	private static String DRIVER_CLASS_NAME = "com.mysql.cj.jdbc.Driver";
	private static String URL = "jdbc:mysql://localhost:3306/emp";
	private static String USERNAME = "root";
	private static String PASSWORD = "userAdmin";
	private static ConnectionFactory connectionFactory;
	
	private ConnectionFactory() {
		try {
			Class.forName(DRIVER_CLASS_NAME);
		}
		catch(ClassNotFoundException e) {
			System.err.println("JDBC Driver Not Found: "+e.getMessage());
		}
	}
	
	public Connection getConnection() throws SQLException {
		return DriverManager.getConnection(URL, USERNAME, PASSWORD);
	}
	
	public static ConnectionFactory getInstance() {
		if(connectionFactory == null) {
			connectionFactory = new ConnectionFactory();
		}
		return connectionFactory;
	}
	
}
