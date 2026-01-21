package com.example;

import org.junit.Test;

import com.example.UserManager;

import static org.junit.Assert.*;

public class UserManagerTest {
    
    @Test
    public void testGetUsername() {
        UserManager user = new UserManager("john", "john@example.com", "password123");
        assertEquals("john", user.getUsername());
    }
    
    @Test
    public void testGetEmail() {
        UserManager user = new UserManager("john", "john@example.com", "password123");
        assertEquals("john@example.com", user.getEmail());
    }
    
    @Test
    public void testValidateEmail() {
        UserManager user = new UserManager("john", "john@example.com", "password123");
        assertTrue(user.validateEmail());
    }
    
    @Test
    public void testValidateEmailInvalid() {
        UserManager user = new UserManager("john", "invalid-email", "password123");
        assertFalse(user.validateEmail());
    }
    
    @Test
    public void testValidatePassword() {
        UserManager user = new UserManager("john", "john@example.com", "password123");
        assertTrue(user.validatePassword());
    }
    
    @Test
    public void testValidatePasswordShort() {
        UserManager user = new UserManager("john", "john@example.com", "short");
        assertFalse(user.validatePassword());
    }
    
    @Test
    public void testGetUserInfo() {
        UserManager user = new UserManager("john", "john@example.com", "password123");
        String info = user.getUserInfo();
        assertTrue(info.contains("john"));
        assertTrue(info.contains("john@example.com"));
    }

        @Test
    public void testUpdateProfile() {
        UserManager user = new UserManager("john", "john@example.com", "password123");
        user.updateProfile("newemail@example.com", "123 Main St");
        assertEquals("newemail@example.com", user.getEmail());
        assertEquals("123 Main St", user.getAddress());
    }
    
    @Test
    public void testIsAdult() {
        UserManager user = new UserManager("john", "john@example.com", "password123");
        user.setAge(20);
        assertTrue(user.isAdult());
    }
    
    @Test
    public void testIsNotAdult() {
        UserManager user = new UserManager("john", "john@example.com", "password123");
        user.setAge(15);
        assertFalse(user.isAdult());
    }
}