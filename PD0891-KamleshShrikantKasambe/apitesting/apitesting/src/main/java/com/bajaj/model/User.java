package com.bajaj.model;

public class User {
	 private String firstName;
	    private String lastName;
	    private Long phoneNumber;
	    private String emailId;
	    
	    public User() {}
	    
	    public User(String firstName, String lastName, Long phoneNumber, String emailId) {
	        this.firstName = firstName;
	        this.lastName = lastName;
	        this.phoneNumber = phoneNumber;
	        this.emailId = emailId;
	    }
	    
	    public String getFirstName() { return firstName; }
	    public void setFirstName(String firstName) { this.firstName = firstName; }
	    
	    public String getLastName() { return lastName; }
	    public void setLastName(String lastName) { this.lastName = lastName; }
	    
	    public Long getPhoneNumber() { return phoneNumber; }
	    public void setPhoneNumber(Long phoneNumber) { this.phoneNumber = phoneNumber; }
	    
	    public String getEmailId() { return emailId; }
	    public void setEmailId(String emailId) { this.emailId = emailId; }
	    
	    @Override
	    public String toString() {
	        return "User{firstName='" + firstName + "', lastName='" + lastName + 
	               "', phoneNumber=" + phoneNumber + ", emailId='" + emailId + "'}";
	    }
}
