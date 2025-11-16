package com.example.carrier.dto;

public class DriverDto {
   private long id;
   private String email;
   private long phone;
   private String address;
   private String status;
   private String mcNumber;
   private String dotNumber;
   
   public long getId() {
	return id;
   }
   public void setId(long id) {
	this.id = id;
   }
   public String getEmail() {
	return email;
   }
   public void setEmail(String email) {
	this.email = email;
   }
   public long getPhone() {
	return phone;
   }
   public void setPhone(long phone) {
	this.phone = phone;
   }
   public String getAddress() {
	return address;
   }
   public void setAddress(String address) {
	this.address = address;
   }
   public String getStatus() {
	return status;
   }
   public void setStatus(String status) {
	this.status = status;
   }
   public String getMcNumber() {
	return mcNumber;
   }
   public void setMcNumber(String mcNumber) {
	this.mcNumber = mcNumber;
   }
   public String getDotNumber() {
	return dotNumber;
   }
   public void setDotNumber(String dotNumber) {
	this.dotNumber = dotNumber;
   }
   
   
}
