package com.example.employee_management.modal;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.persistence.CascadeType;


import jakarta.persistence.OneToMany;
import jakarta.persistence.Column;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Size;


@Entity
@Table(name="employee")
public class Employee {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	
	@Column(unique=true)
	private String empcode;
	
	private String name;
	private String username;
	private String role;
	
	@Email(message="invalid email")
	private String email;
	private String passward;
	
	@Past(message="must be in past")
	
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
	private LocalDate dob;
	private double sallary;
	
	@Size(max=10)
	private String gender;
	
	@Size(max=20)
	private String status;
	private String address;
	
	@Size(max= 100)
	private String designation; 
	
	@Column(name="imagePath")
	private String imagePath;
	
    @OneToMany(mappedBy = "employee", cascade=CascadeType.ALL, orphanRemoval=true)
	private List<EmployeeBankDetails> bankDetails=new ArrayList<>();
	
    public Employee() {}
    
    public Employee(Long id, String empcode, String name, String username, String role,  String email, String password, LocalDate dob, double sallary, String gender, String status, String address, String designation, String imagePath, List<String>bankDetails) {
    	this.id=id;
    	this.empcode=empcode;
    	this.name=name;
    	this.username=username;
    	this.role=role;
    	this.email=email;
    	this.passward=passward;
    	this.dob=dob;
    	this.sallary=sallary;
    	this.gender=gender;
    	this.status=status;
    	this.address=address;
    	this.designation=designation;
    	this.imagePath=imagePath;
    	

    }
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id=id;
	}
	
	public String getEmpcode() {return empcode;}
	public void setEmpcode(String empcode) {this.empcode=empcode;}
	
	public String getName() {return name;}
	public void setName(String name) {this.name=name;}
	
	public String getUsername() {return username;}
	public void setUsername(String username) {this.username=username;}
	
	public String getRole() {return role;}
	public void setRole(String role) {this.role=role;}
	
	public String getEmail() {return email;}
	public void setEmail(String email) {this.email=email;}
	
	public String getPassward() {return passward;}
	public void setPassward(String passward) {this.passward=passward;}
    
	public LocalDate getDob() {return dob;}
	public void setDob(LocalDate dob) {this.dob=dob;}
	
	public double getSallary() {return sallary;}
	public void setSallary(double sallary) {this.sallary=sallary;}
	
	public String getGender() {return gender;}
	public void setGender(String gender) {this.gender=gender;}
	
	public String getStatus() {return status;}
	public void setStatus(String status) {this.status=status;}
	
	public String getAddress() {return address;}
	public void setAddress(String address) {this.address=address;}
	
	public String getDesignation() {return designation;}
	public void setDesignation(String designation) {this.designation=designation;}
	
	public String getImagePath() { return imagePath; }
	public void setImagePath(String imagePath) {this.imagePath=imagePath;}
	
	public List<EmployeeBankDetails> getBankDetails(){return bankDetails;}
	public void setBankDetails(List<EmployeeBankDetails> bankDetails) {this.bankDetails=bankDetails;}
	
	@Override
	public String toString() {
		return "Employee{" + 
	            "id =" + id +
	            "EmpCode =" + empcode +
	            "Name =" + name +
	            "UserName =" + username +
	            "Role =" + role +
	            "Email =" + email +
	            "Passward =" + passward +
	            "DOB =" + dob +
	            "Sallary =" + sallary +
	            "Gender =" + gender +
	            "Status =" + status +
	            "Address =" + address +
	            "Designation =" + designation +
	            "ImagePath =" + imagePath +
	            "BankDetails =" + bankDetails;
	}
}
