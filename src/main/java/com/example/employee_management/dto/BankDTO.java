package com.example.employee_management.dto;

import jakarta.validation.constraints.NotBlank;

public class BankDTO {
    
	@NotBlank(message="Bank Name is Required")
	private String bankName;
	
	@NotBlank(message="Account Number is Required")
	private String accountNo;
	
	@NotBlank(message="IFSC Code is Required")
	private String ifscCode;
	
	private String empImg;
	
	public BankDTO(String bankName, String accountNo, String ifscCode, String empImg) {
		this.bankName=bankName;
		this.accountNo=accountNo;
		this.ifscCode=ifscCode;
		this.empImg=empImg;
	}
	
	public String getBankName() {return bankName;}
	public void setBankName(String bankName) {this.bankName=bankName;}
	
	public String getAccountNo() {return accountNo;}
	public void setAccountNo(String accountNo) {this.accountNo=accountNo;}
	
	public String getIfscCode() {return ifscCode;}
	public void setIfscCode(String ifscCode) {this.ifscCode=ifscCode;}
	
	public String getEmpImg() {return empImg;}
	public void setEmpImg(String empImg) {this.empImg=empImg;}
	
	@Override
	public String toString() {
		return "bankDetails {" +
	    "bankName =" + bankName +
	    "accountNo =" + accountNo +
	    "ifscCode =" + ifscCode +
	    "EmpImg =" + empImg +
	    "}";
	}
}
