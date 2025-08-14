package com.dev.stringreferencedatatype;

public class WebAppReg {
	
	private String username;
	private String email;
	private String password;
	
	public WebAppReg(String username, String email, String password) {
		if(usernameValidation(username))
			this.username = username;
		else
			System.out.println("Invalid Username, must contain ' ' between FirstName LastName");
		
		if(emailValidation(email))
			this.email = email;
		else
			System.out.println("Invalid Email, must contain @ and end with .com");
		if(passwordValidation(password))
			this.password = password;
		else
			System.out.println("Invalid Password, must contain alphabets, digits and special chars and min. 8 length");
	}

	@Override
	public boolean equals(Object obj) {
		WebAppReg otherObj = (WebAppReg)obj;
		if(this.username.equalsIgnoreCase(otherObj.username) || this.email.equalsIgnoreCase(otherObj.email))
			return true;
		else
			return false;
	}

	@Override
	public String toString() {
		return username + " " + email + " " + password.hashCode();
	}

	public boolean usernameValidation(String username) {
		if(username.trim().contains(" "))
			return true;
		else
			return false;
	}
	
	public boolean emailValidation(String email) {
		if(email.endsWith(".com") && email.contains("@"))
			return true;
		else
			return false;
	}
	
	public boolean passwordValidation(String password) {
		if(password.length() < 8)
			return false;
		boolean hasAlpha = false, hasDigit = false, hasSpecial = false;
		for(int i = 0; i < password.length(); i++) {
			int c = (int)password.charAt(i);
			if(c >= 65 && c <= 90 || c >= 97 && c <= 122)
				hasAlpha = true;
			else if(c >= 48 && c <= 57)
				hasDigit = true;
			else
				hasSpecial = true;
		}
		return hasAlpha && hasDigit && hasSpecial;
	}
	
	public static void main(String[] args) {
		WebAppReg wr = new WebAppReg("Jamie Smith", "jamie@gmail.com", "4R&&%ojosiuerjh");
		System.out.println(wr.toString());
		
		WebAppReg wr1 = new WebAppReg("Jame Smith", "jame@gmail.com", "aowidjaoiwfj44%%");
		if(wr1.equals(wr))
			System.out.println("username or email already exists");
		else
			System.out.println(wr1.toString());
			
	}
}
