package com.testautomation.test.login;

import com.testautomation.ebooking_selenium_test.pageobject.dashboard.ClientDashboardPage;
import com.testautomation.ebooking_selenium_test.pageobject.login.LoginPage;
import com.testautomation.test.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test
    public void clientLoginSuccessfulTest() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.visit();
        ClientDashboardPage clientDashboardPage = loginPage.executeLoginForClient(
                "nandraina.razafindraibe@gmail.com",
                "12345678");
        clientDashboardPage.load();
        String expectedDashboardUrl = "http://localhost:4200/dashboard/client";
        Assert.assertEquals(clientDashboardPage.getCurrentUrl(), expectedDashboardUrl);
        Assert.assertEquals(clientDashboardPage.getProfilConnected(), "Client");
        Assert.assertTrue(clientDashboardPage.isAllClientFunctionalitiesEnabled());
    }

    @Test
    @Parameters({"addressMail", "password", "expectedErrorMessage"})
    public void loginFailWithWrongCredentialsTest(String addressMail, String password, String expectedErrorMessage) {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.visit();
        loginPage.executeLoginForClient(addressMail, password);
        Assert.assertEquals(loginPage.getErrorMessage(), expectedErrorMessage);
    }

    @Test
    @Parameters({"addressMail", "password"})
    public void logWithEmptyFieldTest(String addressMail, String password) {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.visit();
        loginPage.executeLoginForClient(addressMail, password);
        Assert.assertFalse(loginPage.isLoginButtonEnable());
    }
}
