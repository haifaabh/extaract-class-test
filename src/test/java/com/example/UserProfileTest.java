package com.example;

import org.junit.Test;
import static org.junit.Assert.*;

public class UserProfileTest {
    
    @Test
    public void testGetUsername() {
        UserProfile profile = new UserProfile("john", "john@example.com");
        assertEquals("john", profile.getUsername());
    }
    
    @Test
    public void testGetEmail() {
        UserProfile profile = new UserProfile("john", "john@example.com");
        assertEquals("john@example.com", profile.getEmail());
    }
    
    @Test
    public void testValidateEmail() {
        UserProfile profile = new UserProfile("john", "john@example.com");
        assertTrue(profile.validateEmail());
    }
    
    @Test
    public void testGetUserInfo() {
        UserProfile profile = new UserProfile("john", "john@example.com");
        String info = profile.getUserInfo();
        assertTrue(info.contains("john"));
        assertTrue(info.contains("john@example.com"));
    }
}