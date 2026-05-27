package com.testautomation.test.appointment;

import com.testautomation.ebooking_selenium_test.pageobject.dashboard.ClientDashboardPage;
import com.testautomation.ebooking_selenium_test.pageobject.login.LoginPage;
import com.testautomation.test.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class TakeAppointmentTest extends BaseTest {

    @Test
    @Parameters({"addressMail", "password", "date", "expectedRdvDate", "expectedSuccessMessage"})
    public void takeAppointmentSuccessTest(String addressMail, String password, String date, String expectedRdvDate, String expectedSuccessMessage) {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.visit();
        ClientDashboardPage clientDashboardPage = loginPage.executeLoginForClient(addressMail, password);
        clientDashboardPage.load();
        clientDashboardPage.clickAppointmentLink();
        clientDashboardPage.makeAnAppointment(date);
        Assert.assertEquals(clientDashboardPage.getAppointmentSuccessMessage(), expectedSuccessMessage);
        clientDashboardPage.clickAppointmentLink();

        Assert.assertTrue(clientDashboardPage.isNewAppointmentWithPendingStatusDisplayed(
                expectedRdvDate,
                "Plombier",
                "13:00 – 14:00"
        ));
    }
}
