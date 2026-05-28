package com.testautomation.test.register;

import com.testautomation.ebooking_selenium_test.pageobject.login.LoginPage;
import com.testautomation.ebooking_selenium_test.pageobject.register.RegisterClientPage;
import com.testautomation.ebooking_selenium_test.pageobject.register.RegisterPage;
import com.testautomation.ebooking_selenium_test.pageobject.register.RegisterProPage;
import com.testautomation.test.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import java.util.Random;

public class RegisterTest extends BaseTest {

    @Test
    @Parameters({"profil", "firstname", "lastname", "email", "password", "expectedMessage"})
    public void registerSuccessfulTest(@Optional("client") String profil,
                                       String firstname, String lastname, String email, String password, String expectedMessage){
        // Générer un nombre aléatoire de 6 chiffres
        int randomNumber = 100000 + new Random().nextInt(900000);
        // Ajouter le random dans l'email
        String uniqueEmail = email.replace("@", randomNumber + "@");

        LoginPage loginPage = new LoginPage(driver);
        loginPage.visit();

        RegisterPage registerPage;
        if (profil.equalsIgnoreCase("client")) {
            logger.info("Register for client");
            loginPage.goToClientRegisterPage();
            registerPage = new RegisterClientPage(driver);
        } else {
            logger.info("Register for pro");
            loginPage.goToProRegisterPage();
            registerPage = new RegisterProPage(driver);
        }

        registerPage.load();
        LoginPage newLoginPage = registerPage.executeRegister(firstname, lastname, uniqueEmail, password, password);
        newLoginPage.load();
        Assert.assertEquals(registerPage.getSuccessMessage(), expectedMessage);
        Assert.assertEquals(newLoginPage.getCurrentUrl(), "http://localhost:4200/login");
    }
}
