package com.dev.collectionsdemo;

public class DeptStr implements Department<String>{
	
	@Override
	public void deptId(String deptId) {
		System.out.println(deptId);
	}
	
	public static void main(String[] args) {
		
		DeptStr obj2 = new DeptStr();
		obj2.deptId("12234");
	}
}