package com.dev.streamapi;

public class Location {
	private int lId;
	private String lName;
	private String cName;
	public Location(int lId, String lName, String cName) {
		super();
		this.lId = lId;
		this.lName = lName;
		this.cName = cName;
	}
	public int getlId() {
		return lId;
	}
	public String getlName() {
		return lName;
	}
	public String getcName() {
		return cName;
	}
	@Override
	public String toString() {
		return "Location [lId=" + lId + ", lName=" + lName + ", cName=" + cName + "]";
	}
	
}
