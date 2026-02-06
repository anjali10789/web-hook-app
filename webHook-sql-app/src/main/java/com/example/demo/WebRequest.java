package com.example.demo;

public class WebRequest {
	
	private String name;
	private int regNo;
	private String email;
	//private String address;
	
	public WebRequest() {}

	public WebRequest(String name, int regNo, String email, String address) {
		
		this.name = name;
		this.regNo = regNo;
		this.email = email;
		//this.address = address;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getRegNo() {
		return regNo;
	}

	public void setRegNo(int regNo) {
		this.regNo = regNo;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

//	public String getAddress() {
//		return address;
//	}
//
//	public void setAddress(String address) {
//		this.address = address;
//	}
//	
//	

}
