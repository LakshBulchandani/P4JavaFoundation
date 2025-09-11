package com.dev.jdbcdemo;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class RunProduct {

	public static void main(String[] args) throws IOException {
		
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		ProductDAO dao = new ProductDAO();
		Product product = new Product();
		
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
		
		product.setProduct_id(pid);
		product.setProduct_name(pName);
		product.setCustomer_name(cName);
		product.setPrice(price);
		product.setDop(dop);
		product.setLocation(loc);
		dao.addProduct(product);
		
		Product updateProduct = new Product();
		System.out.println("Enter product id");
		pid = br.readLine();
		System.out.println("Enter new Price");
		price = Double.parseDouble(br.readLine());
		
		updateProduct.setProduct_id(pid);
		updateProduct.setPrice(price);
		dao.updateProduct(updateProduct);
		
		System.out.println("Enter product id");
		pid = br.readLine();
		dao.getProductById(pid);
		System.out.println("Enter product id");
		pid = br.readLine();
		dao.deleteProduct(pid);
	}

}
