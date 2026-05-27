package com.testautomation.ebooking_selenium_test.pageobject.dashboard;

import com.testautomation.ebooking_selenium_test.pageobject.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProDashboardPage extends DashboardPage {

    private final By logOutButtonLocator = By.className("logout-btn");

    public ProDashboardPage(WebDriver driver) {
        super(driver);
    }

    public void load(){
        waitForElement(logOutButtonLocator);
    }
}