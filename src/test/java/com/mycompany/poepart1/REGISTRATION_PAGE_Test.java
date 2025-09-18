package com.mycompany.poepart1;

import javax.swing.JOptionPane;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import com.mycompany.poepart1.REGISTRATION_VALIDATOR;
import org.junit.Before;


public class REGISTRATION_PAGE_Test {




    private REGISTRATION_VALIDATOR validator;

  
    public void setUp() {
        validator = new REGISTRATION_VALIDATOR();
    }

    // --- Username Tests ---
    @Test
    public void testValidUsername() {
        assertTrue(validator.isUsernameValid("abc_d"));
    }

    @Test
    public void testInvalidUsernameTooLong() {
        assertFalse(validator.isUsernameValid("abcdef_"));
    }

    @Test
    public void testInvalidUsernameNoUnderscore() {
        assertFalse(validator.isUsernameValid("abcd"));
    }

    // --- Password Tests ---
    @Test
    public void testValidPassword() {
        assertTrue(validator.isPasswordValid("Password1!"));
    }

    @Test
    public void testInvalidPasswordNoCapital() {
        assertFalse(validator.isPasswordValid("password1!"));
    }

    @Test
    public void testInvalidPasswordNoNumber() {
        assertFalse(validator.isPasswordValid("Password!"));
    }

    @Test
    public void testInvalidPasswordNoSpecialChar() {
        assertFalse(validator.isPasswordValid("Password1"));
    }

    @Test
    public void testInvalidPasswordTooShort() {
        assertFalse(validator.isPasswordValid("Pwd1!"));
    }

    // --- Cell Phone Number Tests ---
    @Test
    public void testValidPhoneNumber() {
        assertTrue(validator.isCellPhoneNumberValid("9876543210"));
    }

    @Test
    public void testInvalidPhoneStartsWith1() {
        assertFalse(validator.isCellPhoneNumberValid("1234567890"));
    }

    @Test
    public void testInvalidPhoneTooShort() {
        assertFalse(validator.isCellPhoneNumberValid("98765432"));
    }

   
    public void testInvalidPhoneLetters() {
        assertFalse(validator.isCellPhoneNumberValid("98seven54321"));
    }
}
 