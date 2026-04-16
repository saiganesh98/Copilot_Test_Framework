package com.saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

/**
 * LoginPage - Page Object class for SauceDemo login page
 * Contains locators and methods to interact with login page elements
 */
public class LoginPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // Locators for login page elements
    private static final By USERNAME_INPUT = By.id("user-name");
    private static final By PASSWORD_INPUT = By.id("password");
    private static final By LOGIN_BUTTON = By.id("login-button");
    private static final By ERROR_MESSAGE = By.cssSelector("[data-test='error']");
    private static final By INVENTORY_CONTAINER = By.id("inventory_container");
    // Password breach popup locators
    private static final By PASSWORD_BREACH_MODAL = By.cssSelector("[data-test='modal']");
    private static final By PASSWORD_BREACH_CLOSE_BUTTON = By.xpath("//button[contains(text(), 'OK')]");

    /**
     * Constructor to initialize LoginPage with WebDriver instance
     */
    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    /**
     * Get the username input field
     */
    public WebElement getUsernameField() {
        return wait.until(ExpectedConditions.presenceOfElementLocated(USERNAME_INPUT));
    }

    /**
     * Get the password input field
     */
    public WebElement getPasswordField() {
        return wait.until(ExpectedConditions.presenceOfElementLocated(PASSWORD_INPUT));
    }

    /**
     * Get the login button
     */
    public WebElement getLoginButton() {
        return wait.until(ExpectedConditions.elementToBeClickable(LOGIN_BUTTON));
    }

    /**
     * Get error message element (if present)
     */
    public WebElement getErrorMessage() {
        try {
            return driver.findElement(ERROR_MESSAGE);
        } catch (Exception e) {
            return null;
        }
    }

    /**
     * Enter username in the username field
     */
    public void enterUsername(String username) {
        WebElement usernameField = getUsernameField();
        usernameField.clear();
        usernameField.sendKeys(username);
    }

    /**
     * Enter password in the password field
     */
    public void enterPassword(String password) {
        WebElement passwordField = getPasswordField();
        passwordField.clear();
        passwordField.sendKeys(password);
    }

    /**
     * Click on the login button
     */
    public void clickLoginButton() {
        getLoginButton().click();
    }

    /**
     * Perform login with username and password
     */
    public void login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLoginButton();
    }

    /**
     * Check if password breach modal is displayed
     */
    public boolean isPasswordBreachModalDisplayed() {
        try {
            WebElement modal = wait.until(ExpectedConditions.presenceOfElementLocated(PASSWORD_BREACH_MODAL));
            return modal.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Close the password breach notification popup
     */
    public void closePasswordBreachModal() {
        try {
            WebElement closeButton = wait.until(ExpectedConditions.elementToBeClickable(PASSWORD_BREACH_CLOSE_BUTTON));
            closeButton.click();
        } catch (Exception e) {
            // Modal not present, continue with test
        }
    }

    /**
     * Check if login was successful by verifying inventory page is displayed
     */
    public boolean isLoginSuccessful() {
        try {
            // Close password breach modal if it appears
            closePasswordBreachModal();
            
            wait.until(ExpectedConditions.presenceOfElementLocated(INVENTORY_CONTAINER));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Get error message text
     */
    public String getErrorMessageText() {
        WebElement error = getErrorMessage();
        return error != null ? error.getText() : "";
    }

    /**
     * Check if error message is displayed
     */
    public boolean isErrorMessageDisplayed() {
        return getErrorMessage() != null;
    }
}
