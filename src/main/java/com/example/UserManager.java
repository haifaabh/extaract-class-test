package com.example;

public class UserManager {
    private String username;
    private String email;
    private String password;
    private int age;
    private String address;
    private String phoneNumber;
    
    public UserManager(String username, String email, String password) {
        this.username = username;
        this.email = email;
        this.password = password;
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
    
    public String getPassword() {
        return password;
    }
    
    public void setPassword(String password) {
        this.password = password;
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
    
    public boolean validatePassword() {
        return password != null && password.length() >= 8;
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