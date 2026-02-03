package com.example.employee_management.dto;

import java.time.LocalDate;
import java.util.List;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public class EmployeeRequestDTO {
    
	@NotBlank(message="Name is Required")
	private String name;
	
	@NotBlank(message="UserName is Required")
	private String username;
	
	private String role;
	
	@Email(message="Email Must be Valid")
	@NotBlank(message="Email is Required")
	private String email;
	
	@NotBlank(message="Password is Required")
	private String password;
	
	@NotBlank(message="DOB is Required")
	private LocalDate dob;
	
	@Positive(message="Salary must be greter than 0")
	@NotBlank(message="Sallary is Required")
	private double salary;
	
	@NotBlank(message="Gender is Required")
	private String gender;
	
	@NotBlank(message="Status is Required")
	private String status;
	
	@NotBlank(message="Address is Required")
	private String address;
	
	@NotBlank(message="Designation is Required")
    private String designation;
    
    private List<BankDTO> bank;
    
    public EmployeeRequestDTO() { }
    
    public EmployeeRequestDTO(String name, String username, String role, String email, String password, LocalDate dob, double salary,String gender,String status, String address, String designation, List<BankDTO> bank) {
    	this.name=name;
    	this.username=username;
    	this.role=role;
    	this.email=email;
    	this.password=password;
    	this.dob=dob;
    	this.salary=salary;
    	this.gender=gender;
    	this.status=status;
    	this.address=address;
    	this.designation=designation;
    	this.bank=bank;
    	
    }
    

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }
    
    public String getRole() {return role;}
    public void setRole(String role) {this.role=role;}

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public LocalDate getDob() {
        return dob;
    }

    public void setDob(LocalDate dob) {
        this.dob = dob;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getDesignation() {
        return designation;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }
    
 

    public List<BankDTO> getBank() {
        return bank;
    }

    public void setBank(List<BankDTO                                                                       > bank) {
        this.bank = bank;
    }

    @Override
    public String toString() {
        return "EmployeeDTO{" +
                ", name='" + name + '\'' +
                ", username='" + username + '\'' +
                ", role ='" + role + '\'' +
                ", email='" + email + '\'' +
                ", password='" + password + '\'' +
                ", dob=" + dob +
                ", salary=" + salary +
                ", gender='" + gender + '\'' +
                ", status='" + status + '\'' +
                ", address='" + address + '\'' +
                ", designation='" + designation + '\'' +
                ", bank=" + bank +
                '}';
    }
}
