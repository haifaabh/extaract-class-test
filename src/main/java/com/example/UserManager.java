package com.example;

public class UserManager {
    private UserProfile profile;
    private String password;
    
    public UserManager(String username, String email, String password) {
        this.profile = new UserProfile(username, email);
        this.password = password;
    }
    
    public UserProfile getProfile() {
        return profile;
    }
    
    public String getPassword() {
        return password;
    }
    
    public void setPassword(String password) {
        this.password = password;
    }
    
    public boolean validatePassword() {
        return password != null && password.length() >= 8;
    }
    
    // Delegate methods to profile
    public String getUsername() {
        return profile.getUsername();
    }
    
    public String getEmail() {
        return profile.getEmail();
    }
    
    public boolean validateEmail() {
        return profile.validateEmail();
    }
    
    public String getUserInfo() {
        return profile.getUserInfo();
    }
}