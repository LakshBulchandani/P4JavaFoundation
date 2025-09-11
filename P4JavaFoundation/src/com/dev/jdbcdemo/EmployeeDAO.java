package com.dev.jdbcdemo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class EmployeeDAO {
	Connection connection = null;
	PreparedStatement preparedStatement = null;
	ResultSet resultSet = null;
	
	public EmployeeDAO() {
		super();
	}
	
	public Connection getConnect() throws SQLException {
		Connection connection;
		connection = ConnectionFactory.getInstance().getConnection();
		return connection;
	}
	
	public void addEmployee(Employee employee) {
		try {
			String sql = "insert into emp values(?,?,?)";
			connection = getConnect();
			
			preparedStatement = connection.prepareStatement(sql);
			preparedStatement.setInt(1, employee.getEid());
			preparedStatement.setString(2, employee.getEname());
			preparedStatement.setInt(3, employee.getSal());
			
			preparedStatement.executeUpdate();
			System.out.println("Data Inserted Successfully");
		}
		catch(SQLException sqle) {
			System.err.println(sqle);
		}
		finally {
			try {
				if(preparedStatement != null)
					preparedStatement.close();
				if(connection != null)
					connection.close();
			}
			catch(SQLException ex) {
				System.err.println(ex);
			}
			catch(Exception e) {
				System.err.println(e);
			}
		}
	}
	
	public void updateEmployee(Employee employee) {
		Connection connection = null;
		PreparedStatement preparedStatement = null;
		try {
			String sql = "update emp set ename=? where eid=?";
			connection = getConnect();
			
			preparedStatement = connection.prepareStatement(sql);
			preparedStatement.setString(1, employee.getEname());
			preparedStatement.setInt(2, employee.getEid());
			preparedStatement.executeUpdate();
			System.out.println("Data Updated Successfully");
		}
		catch(SQLException sqle) {
			System.err.println(sqle);
		}
		finally {
			try {
				if(preparedStatement != null)
					preparedStatement.close();
				if(connection != null)
					connection.close();
			}
			catch(SQLException ex) {
				System.err.println(ex);
			}
			catch(Exception e) {
				System.err.println(e);
			}
		}
	}
	
	public void deleteEmployee(int eid) {
		Connection connection = null;
		PreparedStatement preparedStatement = null;
		try {
			String sql = "delete from emp where eid=?";
			connection = getConnect();
			
			preparedStatement = connection.prepareStatement(sql);
			preparedStatement.setInt(1, eid);
			preparedStatement.executeUpdate();
			System.out.println("Data Deleted Successfully");
		}
		catch(SQLException sqle) {
			System.err.println(sqle);
		}
		finally {
			try {
				if(preparedStatement != null)
					preparedStatement.close();
				if(connection != null)
					connection.close();
			}
			catch(SQLException ex) {
				System.err.println(ex);
			}
			catch(Exception e) {
				System.err.println(e);
			}
		}
	}
	
	public Employee getEmployeeById(int eid) {
		Connection connection = null;
		PreparedStatement preparedStatement = null;
		ResultSet resultSet = null;
		Employee employee = null;
		try {
			System.out.println("Searching for Employee with Id: "+eid);
			String sql = "select * from emp where eid=?";
			connection = getConnect();
			
			preparedStatement = connection.prepareStatement(sql);
			preparedStatement.setInt(1, eid);
			resultSet = preparedStatement.executeQuery();
			if(resultSet.next()) {
				employee = new Employee();
				employee.setEid(resultSet.getInt("eid"));
				employee.setEname(resultSet.getString("ename"));
				employee.setSal(resultSet.getInt("sal"));
				System.out.println(resultSet.getInt(1)+ " "+ resultSet.getString(2)+" "+resultSet.getInt(3));
			}
			System.out.println("Data Retrieved Successfully");
		}
		catch(SQLException sqle) {
			System.err.println(sqle);
		}
		finally {
			try {
				if(preparedStatement != null)
					preparedStatement.close();
				if(connection != null)
					connection.close();
			}
			catch(SQLException ex) {
				System.err.println(ex);
			}
			catch(Exception e) {
				System.err.println(e);
			}
		}
		return employee;
	}
}
