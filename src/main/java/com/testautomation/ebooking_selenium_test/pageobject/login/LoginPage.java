package com.testautomation.ebooking_selenium_test.pageobject.login;

import com.testautomation.ebooking_selenium_test.pageobject.BasePage;
import com.testautomation.ebooking_selenium_test.pageobject.dashboard.ClientDashboardPage;
import com.testautomation.ebooking_selenium_test.pageobject.dashboard.DashboardPage;
import com.testautomation.ebooking_selenium_test.pageobject.dashboard.ProDashboardPage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class LoginPage extends BasePage {
    private By addressMailFieldLocator = By.id("email");
    private By passwordFieldLocator = By.id("password");
    private By submitButtonLocator = By.id("btn-submit");
    private By snackbarMessageLocator = By.cssSelector(".snack-error .mdc-snackbar__label");

    private By registerAsClientLinkLocator = By.cssSelector("a.reg-link:nth-child(1)");
    private By registerAsProLinkLocator = By.cssSelector("a.reg-link:nth-child(2)");

    private final String loginPageUrl = "http://localhost:4200/login";

    public  LoginPage(WebDriver driver) {
        super(driver);
    }

    public void visit() {
        super.visit(loginPageUrl);
    }

    public void load() {
        waitForElement(submitButtonLocator);
    }

    public void goToClientRegisterPage(){
        driver.findElement(registerAsClientLinkLocator).click();
    }

    public void goToProRegisterPage(){
        driver.findElement(registerAsProLinkLocator).click();
    }

    public void enterAddress(String addressMail) {
        driver.findElement(addressMailFieldLocator).sendKeys(addressMail);
    }

    public void enterPassword(String password) {
        driver.findElement(passwordFieldLocator).sendKeys(password);
    }

    public void pushSubmitButton() {
        driver.findElement(submitButtonLocator).click();
    }

    public ClientDashboardPage executeLoginForClient(String addressMail, String password) {
        enterAddress(addressMail);
        enterPassword(password);
        pushSubmitButton();
        return new ClientDashboardPage(driver);
    }

    public String getErrorMessage(){
        WebElement errorMessageElement = waitForElement(snackbarMessageLocator);
        return errorMessageElement.getText();
    }

    public boolean isLoginButtonEnable() {
        return driver.findElement(submitButtonLocator).isEnabled();
    }
}
