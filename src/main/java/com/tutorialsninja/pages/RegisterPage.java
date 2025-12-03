package com.tutorialsninja.pages;

import com.tutorialsninja.utilities.Utility;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;

public class RegisterPage extends Utility {

    @CacheLookup
    @FindBy(id = "input-firstname")
    WebElement firstName;

    @CacheLookup
    @FindBy(id = "input-lastname")
    WebElement lastName;

    @CacheLookup
    @FindBy(id = "input-email")
    WebElement email;

    @CacheLookup
    @FindBy(id = "input-telephone")
    WebElement telephone;

    @CacheLookup
    @FindBy(id = "input-password")
    WebElement password;

    @CacheLookup
    @FindBy(id = "input-confirm")
    WebElement confirmPassword;

    @CacheLookup
    @FindBy(xpath = "//input[@name='newsletter' and @value='1']")
    WebElement subscribeYes;

    @CacheLookup
    @FindBy(xpath = "//input[@name='agree']")
    WebElement privacyPolicy;

    @CacheLookup
    @FindBy(xpath = "//input[@value='Continue']")
    WebElement continueButton;

    @CacheLookup
    @FindBy(xpath = "//h1[contains(text(),'Your Account Has Been Created!')]")
    WebElement successMessage;

    @CacheLookup
    @FindBy(xpath = "//a[contains(text(),'Continue')]")
    WebElement finalContinueBtn;

    public void enterFirstName(String fName) {
        sendTextToElement(firstName, fName);
    }

    public void enterLastName(String lName) {
        sendTextToElement(lastName, lName);
    }

    public void enterEmail(String mail) {
        sendTextToElement(email, mail);
    }

    public void enterTelephone(String phone) {
        sendTextToElement(telephone, phone);
    }

    public void enterPassword(String pwd) {
        sendTextToElement(password, pwd);
    }

    public void enterConfirmPassword(String pwd) {
        sendTextToElement(confirmPassword, pwd);
    }

    public void clickSubscribeYes() {
        clickOnElement(subscribeYes);
    }

    public void clickPrivacyPolicy() {
        clickOnElement(privacyPolicy);
    }

    public void clickContinue() {
        clickOnElement(continueButton);
    }

    public String getSuccessMessage() {
        return getTextFromElement(successMessage);
    }

    public void clickFinalContinue() {
        clickOnElement(finalContinueBtn);
    }
}
