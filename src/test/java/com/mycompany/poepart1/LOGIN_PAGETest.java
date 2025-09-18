 package com.mycompany.poepart1;


import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

public class LOGIN_PAGETest {

    private LOGIN_PAGE loginPage;


    public void setUp() {
        loginPage = new LOGIN_PAGE();

        // Set up test credentials (make sure REGISTRATION_PAGE allows access)
        REGISTRATION_PAGE.Username = "Sphokazi";
        REGISTRATION_PAGE.Password = "Nkabi";
    }

    @Test
    public void testLoginValidCredentials() {
        assertTrue(loginPage.isLoginValid("Sphokazi", "Nkabi"));
    }

    @Test
    public void testLoginInvalidUsername() {
        assertFalse(loginPage.isLoginValid("WrongUser", "Nkabi"));
    }

    @Test
    public void testLoginInvalidPassword() {
        assertFalse(loginPage.isLoginValid("Sphokazi", "WrongPass"));
    }

    @Test
    public void testLoginInvalidCredentials() {
        assertFalse(loginPage.isLoginValid("WrongUser", "WrongPass"));
    }

    @Test
    public void testLoginEmptyCredentials() {
        assertFalse(loginPage.isLoginValid("", ""));
    }

    @Test
    public void testLoginNullCredentials() {
        assertThrows(NullPointerException.class, () -> {
            loginPage.isLoginValid(null, null);
        });
    }


}
