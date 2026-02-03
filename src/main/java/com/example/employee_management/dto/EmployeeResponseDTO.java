package com.example.employee_management.dto;

import java.time.LocalDate;
import java.util.List;

public class EmployeeResponseDTO  {

	    private Long id;
	    private String empcode;
	    private String name;
	    private String username;
	    private String email;
	    private LocalDate dob;
	    private double salary;
	    private String gender;
	    private String status;
	    private String address;
	    private String designation;

	    private String imagePath;
	    private List<BankDTO> bank;
	    
	    public EmployeeResponseDTO() {}
	    
	    public EmployeeResponseDTO(Long id, String empcode, String name, String username, String email, LocalDate dob, double salary, String gender, String status, String address, String designation, String imagePath, List<BankDTO> bank) {
	    	this.id=id;
	    	this.empcode=empcode;
	    	this.name=name;
	    	this.username=username;
	    	this.email=email;
	    	this.dob=dob;
	    	this.salary=salary;
	    	this.gender=gender;
	    	this.status=status;
	    	this.address=address;
	    	this.designation=designation;
	    	this.imagePath=imagePath;
	    	this.bank=bank;
	    }
	    
	    public Long getId() {return id;}
	    public void setId(Long id) {this.id=id;}
	    
	    public String getEmpcode() {
	        return empcode;
	    }

	    public void setEmpcode(String empcode) {
	        this.empcode = empcode;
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

	    public String getEmail() {
	        return email;
	    }

	    public void setEmail(String email) {
	        this.email = email;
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
	    
	    public String getImagePath() {return imagePath;}
	    public void setImagePath(String imagePath) {this.imagePath=imagePath;}

	    public List<BankDTO> getBank() {
	        return bank;
	    }

	    public void setBank(List<BankDTO                                                                       > bank) {
	        this.bank = bank;
	    }

	    @Override
	    public String toString() {
	        return "EmployeeDTO{" +
	                "Id =" + id  +
	                "empcode='" + empcode + '\'' +
	                ", name='" + name + '\'' +
	                ", username='" + username + '\'' +
	                ", email='" + email + '\'' +
	                ", dob=" + dob +
	                ", salary=" + salary +
	                ", gender='" + gender + '\'' +
	                ", status='" + status + '\'' +
	                ", address='" + address + '\'' +
	                ", designation='" + designation + '\'' +
	                "ImagePath =" + imagePath +
	                ", bank=" + bank +
	                '}';
	    }
	}


