package com.testautomation.ebooking_selenium_test.pageobject.register;

import org.openqa.selenium.WebDriver;

public class RegisterProPage extends RegisterPage{

    public RegisterProPage(WebDriver driver) {
        super(driver);
    }

    public void visit() {
        String registerPrpPageUrl = "http://localhost:4200/register/pro";
        super.visit(registerPrpPageUrl);
    }
}
