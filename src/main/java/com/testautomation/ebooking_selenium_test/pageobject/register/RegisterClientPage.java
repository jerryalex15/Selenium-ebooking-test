package com.testautomation.ebooking_selenium_test.pageobject.register;

import org.openqa.selenium.WebDriver;

public class RegisterClientPage extends RegisterPage{

    public RegisterClientPage(WebDriver driver) {
        super(driver);
    }

    public void visit() {
        String registerClientPageUrl = "http://localhost:4200/register/client";
        super.visit(registerClientPageUrl);
    }
}
