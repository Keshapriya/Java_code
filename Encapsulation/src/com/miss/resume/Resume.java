package com.miss.resume;

public class Resume {
private String email;

public String getEmail() {
	return this.email;
}
public void setEmail(String email) {
	if (email.contains("@"))
		System.out.println("Email is valid");
	else
		System.out.println("Invalid Email as it doesn't contain @");
}
}
