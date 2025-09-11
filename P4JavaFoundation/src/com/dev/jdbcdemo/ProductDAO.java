package com.dev.jdbcdemo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ProductDAO {
	Connection connection = null;
	PreparedStatement preparedStatement = null;
	ResultSet resultSet = null;
	public ProductDAO() {
		super();
	}
	
	public Connection getConnect() throws SQLException {
		Connection connection;
		connection = ConnectionFactory.getInstance().getConnection();
		return connection;
	}
	
	public void addProduct(Product product) {
		try {
			String sql = "insert into product values(?,?,?,?,?,?)";
			connection = getConnect();
			preparedStatement = connection.prepareStatement(sql);
			preparedStatement.setString(1, product.getProduct_id());
			preparedStatement.setString(2, product.getProduct_name());
			preparedStatement.setString(3, product.getCustomer_name());
			preparedStatement.setDouble(4, product.getPrice());
			preparedStatement.setDate(5, product.getDop());
			preparedStatement.setString(6, product.getLocation());
			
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
	
	public void updateProduct(Product product) {
		Connection connection = null;
		PreparedStatement preparedStatement = null;
		try {
			String sql = "update product set price=? where product_id=?";
			connection = getConnect();
			
			preparedStatement = connection.prepareStatement(sql);
			preparedStatement.setDouble(1, product.getPrice());
			preparedStatement.setString(2, product.getProduct_id());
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
	
	public void deleteProduct(String product_id) {
		Connection connection = null;
		PreparedStatement preparedStatement = null;
		try {
			String sql = "delete from product where product_id=?";
			connection = getConnect();
			
			preparedStatement = connection.prepareStatement(sql);
			preparedStatement.setString(1, product_id);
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
	
	public Product getProductById(String product_id) {
		Connection connection = null;
		PreparedStatement preparedStatement = null;
		ResultSet resultSet = null;
		Product product = null;
		try {
			System.out.println("Searching for Product with Id: "+product_id);
			String sql = "select * from product where product_id=?";
			connection = getConnect();
			
			preparedStatement = connection.prepareStatement(sql);
			preparedStatement.setString(1, product_id);
			resultSet = preparedStatement.executeQuery();
			if(resultSet.next()) {
				product = new Product();
				product.setProduct_id(resultSet.getString("product_id"));
				product.setProduct_name(resultSet.getString("product_name"));
				product.setCustomer_name(resultSet.getString("customer_name"));
				product.setPrice(resultSet.getDouble("price"));
				product.setDop(resultSet.getDate("dop"));
				product.setLocation(resultSet.getString("location"));
				
				System.out.println(resultSet.getString(1)+ " "+ resultSet.getString(2)+" "+resultSet.getString(3)+" "+resultSet.getDouble(4)
				+" "+resultSet.getDate(5)+" "+resultSet.getString(6));
			}
			System.out.println("Data Retrieved Successfully");
		}
		catch(SQLException sqle) {
			System.err.println(sqle);
		}
		finally {
			try {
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
		return product;
	}
}
