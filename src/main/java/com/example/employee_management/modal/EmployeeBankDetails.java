package com.example.employee_management.modal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="employee_bank_details")
public class EmployeeBankDetails {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	
	
	private String bankName;
	
	@ManyToOne
	@JoinColumn(name = "employee_id")
	private Employee employee;
	
	
	private String accountNo;
	
	
	private String ifscCode;
	
	@Column(name="empImg")
	private String empImg;
	
	public EmployeeBankDetails() {}
	
	public EmployeeBankDetails(Long id, String bankName, String accountNo, String ifscCode, String empImg) {
		 this.id=id;
		 this.bankName=bankName;
		 this.accountNo=accountNo;
		 this.ifscCode=ifscCode;
		 this.empImg=empImg;
	}
	
	public Long getId() { return id;}
	public void setId(Long id) {this.id=id;}
	
	public String getBankName() {return bankName;}
	public void setBankName(String bankName) {this.bankName=bankName;}
	
	public Employee getEmployee() {return employee;}
	public void setEmployee(Employee employee) {this.employee=employee;}
	
	public String getAccountNo() {return accountNo;}
	public void setAccountNo(String accountNo) {this.accountNo=accountNo;}
	
	public String getIfscCode() {return ifscCode;}
	public void setIfscCode(String ifscCode) {this.ifscCode=ifscCode;}
	
	public String getEmpImg() {return empImg;}
	public void setEmpImg(String empImg) {this.empImg=empImg;}
	
	@Override
	public String toString() {
		return "Bank Details {id =" + id +
	       "name =" +  bankName  + 
		   "employee ="+ employee +
		   "accountNo =" + accountNo +
		    "ifscCode =" + ifscCode + 
		    "EmpImg =" + empImg + " ' }";
	}
	
}
