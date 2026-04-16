package com.saucedemo.tests;

import com.saucedemo.base.BaseTest;
import com.saucedemo.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Ignore;
import org.testng.annotations.Test;

/**
 * LoginTest - Test class for SauceDemo login functionality
 * Uses TestNG as a test runner and follows TDD approach
 */
public class LoginTest extends BaseTest {

    private LoginPage loginPage;

    /**
     * Test Case 1: Verify successful login with valid credentials
     * Given: User is on the login page
     * When: User enters valid username and password and clicks login
     * Then: User should be redirected to the inventory page
     */
    @Test(priority = 1, description = "Verify successful login with valid credentials")
    public void testLoginWithValidCredentials() {
        // Arrange
        loginPage = new LoginPage(driver);
        String validUsername = "standard_user";
        String validPassword = "secret_sauce";

        // Act
        loginPage.login(validUsername, validPassword);

        // Assert
        Assert.assertTrue(loginPage.isLoginSuccessful(), 
                "Login failed - User should be redirected to inventory page");
    }

    /**
     * Test Case 2: Verify login fails with invalid password
     * Given: User is on the login page
     * When: User enters valid username but incorrect password and clicks login
     * Then: Error message should be displayed
     */
    @Ignore
    @Test(priority = 2, description = "Verify login fails with invalid password")
    public void testLoginWithInvalidPassword() {
        // Arrange
        loginPage = new LoginPage(driver);
        String validUsername = "standard_user";
        String invalidPassword = "wrong_password";

        // Act
        loginPage.login(validUsername, invalidPassword);

        // Assert
        Assert.assertTrue(loginPage.isErrorMessageDisplayed(), 
                "Error message should be displayed for invalid password");
        Assert.assertTrue(loginPage.getErrorMessageText().contains("Username and password do not match"), 
                "Error message should indicate username and password mismatch");
    }

    /**
     * Test Case 3: Verify login fails with invalid username
     * Given: User is on the login page
     * When: User enters invalid username and valid password and clicks login
     * Then: Error message should be displayed
     */
    @Ignore
    @Test(priority = 3, description = "Verify login fails with invalid username")
    public void testLoginWithInvalidUsername() {
        // Arrange
        loginPage = new LoginPage(driver);
        String invalidUsername = "invalid_user";
        String validPassword = "secret_sauce";

        // Act
        loginPage.login(invalidUsername, validPassword);

        // Assert
        Assert.assertTrue(loginPage.isErrorMessageDisplayed(), 
                "Error message should be displayed for invalid username");
        Assert.assertTrue(loginPage.getErrorMessageText().contains("Username and password do not match"), 
                "Error message should indicate username and password mismatch");
    }

    /**
     * Test Case 4: Verify login fails with empty username
     * Given: User is on the login page
     * When: User leaves username empty and clicks login button
     * Then: Error message should be displayed
     */
    @Ignore
    @Test(priority = 4, description = "Verify login fails with empty username")
    public void testLoginWithEmptyUsername() {
        // Arrange
        loginPage = new LoginPage(driver);
        String emptyUsername = "";
        String validPassword = "secret_sauce";

        // Act
        loginPage.login(emptyUsername, validPassword);

        // Assert
        Assert.assertTrue(loginPage.isErrorMessageDisplayed(), 
                "Error message should be displayed when username is empty");
        Assert.assertTrue(loginPage.getErrorMessageText().contains("Username is required"), 
                "Error message should indicate username is required");
    }

    /**
     * Test Case 5: Verify login fails with empty password
     * Given: User is on the login page
     * When: User leaves password empty and clicks login button
     * Then: Error message should be displayed
     */
    @Ignore
    @Test(priority = 5, description = "Verify login fails with empty password")
    public void testLoginWithEmptyPassword() {
        // Arrange
        loginPage = new LoginPage(driver);
        String validUsername = "standard_user";
        String emptyPassword = "";

        // Act
        loginPage.login(validUsername, emptyPassword);

        // Assert
        Assert.assertTrue(loginPage.isErrorMessageDisplayed(), 
                "Error message should be displayed when password is empty");
        Assert.assertTrue(loginPage.getErrorMessageText().contains("Password is required"), 
                "Error message should indicate password is required");
    }

    /**
     * Test Case 6: Verify login with locked user
     * Given: User is on the login page
     * When: User enters locked user credentials and clicks login
     * Then: Error message should indicate the user is locked
     */
    @Ignore
    @Test(priority = 6, description = "Verify login fails with locked user account")
    public void testLoginWithLockedUser() {
        // Arrange
        loginPage = new LoginPage(driver);
        String lockedUsername = "locked_out_user";
        String validPassword = "secret_sauce";

        // Act
        loginPage.login(lockedUsername, validPassword);

        // Assert
        Assert.assertTrue(loginPage.isErrorMessageDisplayed(), 
                "Error message should be displayed for locked user");
        Assert.assertTrue(loginPage.getErrorMessageText().contains("locked out"), 
                "Error message should indicate user is locked out");
    }
}
