package com.example;

public class UserProfile {
    private String username;
    private String email;
    private int age;
    private String address;
    private String phoneNumber;
    
    public UserProfile(String username, String email) {
        this.username = username;
        this.email = email;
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
    
    public int getAge() {
        return age;
    }
    
    public void setAge(int age) {
        this.age = age;
    }
    
    public String getAddress() {
        return address;
    }
    
    public void setAddress(String address) {
        this.address = address;
    }
    
    public String getPhoneNumber() {
        return phoneNumber;
    }
    
    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }
    
    public boolean validateEmail() {
        return email != null && email.contains("@") && email.contains(".");
    }
    
    public String getUserInfo() {
        return "Username: " + username + ", Email: " + email;
    }
    
    public void updateProfile(String newEmail, String newAddress) {
        this.email = newEmail;
        this.address = newAddress;
    }
    
    public boolean isAdult() {
        return age >= 18;
    }
}