package com.testautomation.ebooking_selenium_test.pageobject.register;

import com.testautomation.ebooking_selenium_test.pageobject.BasePage;
import com.testautomation.ebooking_selenium_test.pageobject.login.LoginPage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class RegisterPage extends BasePage {
    private By prenomFieldLocator = By.id("prenom");
    private By nomFieldLocator = By.id("nom");
    private By emailFieldLocator = By.id("email");
    private By passwordFieldLocator = By.id("motDePasse");
    private By confirmPasswordFieldLocator = By.id("confirmation");
    private By submitButtonLocator = By.id("btn-submit");
    private By snackbarErrorMessageLocator = By.cssSelector(".snack-error .mdc-snackbar__label");
    private By snackbarSuccessMessageLocator = By.cssSelector(".snack-success .mdc-snackbar__label");

    public RegisterPage(WebDriver driver) {
        super(driver);
    }

    public void visit(String url) {
        driver.get(url);
    }

    public void load() {
        waitForElement(submitButtonLocator);
    }

    public void enterFirstName(String firstname) {
        driver.findElement(prenomFieldLocator).sendKeys(firstname);
    }

    public void enterLastName(String lastname) {
        driver.findElement(nomFieldLocator).sendKeys(lastname);
    }

    public void enterAddressMail(String email) {
        driver.findElement(emailFieldLocator).sendKeys(email);
    }

    public void enterPassword(String password) {
        driver.findElement(passwordFieldLocator).sendKeys(password);
    }

    public void enterConfirmPassword(String confirmPassword) {
        driver.findElement(confirmPasswordFieldLocator).sendKeys(confirmPassword);
    }

    public void pushSubmitButton() {
        driver.findElement(submitButtonLocator).click();
    }

    public LoginPage executeRegister(
            String firstname,
            String lastname,
            String email,
            String password,
            String confirmPassword
    ) {
        enterFirstName(firstname);
        enterLastName(lastname);
        enterAddressMail(email);
        enterPassword(password);
        enterConfirmPassword(confirmPassword);
        pushSubmitButton();

        return new LoginPage(driver);
    }

    public String getErrorMessage(){
        WebElement errorMessageElement = waitForElement(snackbarErrorMessageLocator);
        return errorMessageElement.getText();
    }

    public String getSuccessMessage(){
        WebElement successMessageElement = waitForElement(snackbarSuccessMessageLocator);
        return successMessageElement.getText();
    }

}
