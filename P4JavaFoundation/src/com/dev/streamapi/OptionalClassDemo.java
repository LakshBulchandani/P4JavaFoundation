package com.dev.streamapi;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

class User {
	private String name;

	public User(String name) {
		super();
		this.name = name;
	}
	public Optional<String> getName() {
		return Optional.ofNullable(name);
	}
}

public class OptionalClassDemo {
	public static Optional<User> findUserById(String userId) {
		if(userId.equals("admin123"))
			return Optional.of(new User("Laksh"));
		else
			return Optional.empty();	
	}
	public static void main(String[] args) {
		
		Optional<User> user = findUserById("admin123");
		user.ifPresent(u -> u.getName().orElse("Name Not Found"));
		System.out.println(user.flatMap(User::getName).orElse("Not Found"));
		
		List<String> users = Arrays.asList("Prem", "David", "Hari", "Jaya", "Mala", "Alok", "Manoj");
		Optional<String> name = users.stream().filter(u -> u.startsWith("M")).findFirst();
		System.out.println(name.orElse("Not Found"));
	}
}