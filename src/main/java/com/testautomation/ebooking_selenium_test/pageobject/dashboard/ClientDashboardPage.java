package com.testautomation.ebooking_selenium_test.pageobject.dashboard;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class ClientDashboardPage extends DashboardPage{

    private final By logOutButtonLocator = By.className("logout-btn");
    private final By badgeProfilLocator = By.className("role-badge");
    private final By appointmentLinkLocator = By.cssSelector("a.nav-item:nth-child(1)");
    private final By providerLinkLocator = By.cssSelector("a.nav-item:nth-child(2)");
    private final By serviceLinkLocator = By.cssSelector("a.nav-item:nth-child(3)");
    private final By cancelAppointmentButtonsLocator = By.cssSelector("button.btn-icon.danger[title='Annuler']");
    private final By newAppointmentButtonLocator = By.id("new-rdv");
    private By selectLocator = By.cssSelector("select.select-input");
    private By providerInSelectFiledLocator = By.cssSelector("select.select-input option[value='1']");
    private By dateInputFieldLocator = By.id("date");
    private By timeSlotsGridLocator = By.className("creneaux-grid");
    private By timeSlotButtonLocator = By.cssSelector("button.creneau-btn:nth-child(5)");
    private By confirmSubmitButtonLocator = By.cssSelector("button[type='submit']");

    private final By snackbarSuccessMessageLocator = By.cssSelector("mat-snack-bar-container.snack-rdv-success .mdc-snackbar__label");

    public ClientDashboardPage(WebDriver driver) {
        super(driver);
    }

    public void load(){
        waitForElement(logOutButtonLocator);
    }

    public String getProfilConnected() {
        return waitForElement(badgeProfilLocator).getText();
    }

    public boolean areCancelButtonsEnabled() {
        List<WebElement> cancelButtons= waitForElements(cancelAppointmentButtonsLocator);
        return cancelButtons.stream()
                .allMatch(WebElement::isEnabled);
    }

    public boolean isAllClientFunctionalitiesEnabled() {
        return isEnabledElement(appointmentLinkLocator)
                && isEnabledElement(providerLinkLocator)
                && isEnabledElement(serviceLinkLocator)
                && areCancelButtonsEnabled();
    }

    public void clickAppointmentLink() {
        driver.findElement(appointmentLinkLocator).click();
    }

    public void pushNewAppointmentButton() {
        driver.findElement(newAppointmentButtonLocator).click();
    }

    public void chooseSelectOption() {
        driver.findElement(selectLocator).click();
        waitForElement(providerInSelectFiledLocator).click();
    }

    public void chooseDate(String date){
       waitForClickableElement(dateInputFieldLocator).sendKeys(date);
    }

    public void selectTimeSlot() {
        if (isElementDisplayed(timeSlotsGridLocator)) waitForElement(timeSlotButtonLocator).click();
    }

    public void pushConfirmationButton(){
        waitForElement(confirmSubmitButtonLocator).click();
    }

    public void makeAnAppointment(String date) {
        pushNewAppointmentButton();
        chooseSelectOption();
        chooseDate(date);
        selectTimeSlot();
        pushConfirmationButton();
    }

    public String getAppointmentSuccessMessage() {
        return waitForElement(snackbarSuccessMessageLocator).getText();
    }

    public boolean isNewAppointmentWithPendingStatusDisplayed(String date, String providerType, String timeSlot) {
        By newAppointmentLocator = By.xpath(
                "//tbody//tr[td[contains(text(),'" + date + "')] " +
                        "and td[contains(text(),'" + providerType + "')] " +
                        "and td[contains(text(),'" + timeSlot + "')] " +
                        "and .//span[contains(text(),'EN_ATTENTE')]]"
        );
        return waitForElement(newAppointmentLocator).isDisplayed();
    }
}