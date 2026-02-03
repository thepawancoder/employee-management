package com.example.employee_management.dto;

public class LoginRequestDTO {
    
	private String email;
	private String passward;
	
	public LoginRequestDTO() {}
	
	public LoginRequestDTO(String email, String passward) {
		this.email=email;
		this.passward=passward;
	}
	
	public String getEmail() {return email;}
	public void setEmail(String email) {this.email=email;}
	
	public String getPassward() {return passward;}
	public void setPassword(String passward) {this.passward=passward;}
		
}
