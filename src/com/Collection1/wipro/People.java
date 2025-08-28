package com.Collection1.wipro;

public class People {
    
	String First_name;
	String last_name;
	long mobile_no;
	String email;
	String address;
    //people constructor
	People(String First_name,String last_name,long mobile_no,String email,String address){
		this.First_name=First_name;
		this.last_name=last_name;
		this.mobile_no=mobile_no;
		this.email=email;
		this.address=address;
	}
	public String getFirst_Name() {
		return First_name;
	}
	public String getLast_Name() {
		return last_name;
		
	}
	public long getMobile() {
		return mobile_no;
	}
	public String getEmail() {
		return email;
	}
	public String getAddress() {
		return address;
	}
	
}
