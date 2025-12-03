package com.tutorialsninja.pages;

import com.tutorialsninja.utilities.Utility;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;

public class CheckoutPage extends Utility {

    @FindBy (xpath = "//h1[normalize-space()='Checkout']")
    WebElement checkoutTitleText;

    @FindBy(xpath = "//h2[normalize-space()='New Customer']")
    WebElement newCustomerText;

    @FindBy(xpath = "//label[normalize-space()='Guest Checkout']")
    WebElement checkoutAsGuest;

    @FindBy(id = "button-account")
    WebElement buttonAccount;

    @CacheLookup
    @FindBy(id = "input-payment-firstname")
    WebElement firstNameField;

    @CacheLookup
    @FindBy(id = "input-payment-lastname")
    WebElement lastNameField;

    @CacheLookup
    @FindBy(id = "input-payment-email")
    WebElement emailField;

    @CacheLookup
    @FindBy(id = "input-payment-telephone")
    WebElement telephoneField;

    @CacheLookup
    @FindBy(id = "input-payment-address-1")
    WebElement address1Field;

    @CacheLookup
    @FindBy(id = "input-payment-city")
    WebElement cityField;

    @CacheLookup
    @FindBy(id = "input-payment-postcode")
    WebElement postcodeField;

    @CacheLookup
    @FindBy(id = "input-payment-country")
    WebElement countryDropdown;

    @CacheLookup
    @FindBy(id = "input-payment-zone")
    WebElement regionDropdown;

    @CacheLookup
    @FindBy(id = "button-guest")
    WebElement continueButtonGuest;

    @CacheLookup
    @FindBy(xpath = "//input[@id='button-guest']")
    WebElement guestContinueCheckout;

    @CacheLookup
    @FindBy(xpath = "//textarea[@name='comment']")
    WebElement commentText;

    @CacheLookup
    @FindBy(id = "button-shipping-method")
    WebElement continueShippingMethod;

    @CacheLookup
    @FindBy(xpath = "//input[@name='agree']")
    WebElement agreeTerms;

    @CacheLookup
    @FindBy(id = "button-payment-method")
    WebElement paymentMethod;

    @CacheLookup
    @FindBy(xpath = "//input[@id='button-confirm']")
    WebElement confirmCheckout;

    @CacheLookup
    @FindBy(xpath = "//h1[normalize-space()='Your order has been placed!']")
    WebElement orderPlacedMessage;


    public String getCheckoutTitle(){
       return getTextFromElement(checkoutTitleText);
    }

    public String getNewCustomerTitle(){
        return getTextFromElement(newCustomerText);
    }
    public void clickOnCheckOutAsaGuest(){
        clickOnElement(checkoutAsGuest);
    }
    public void clickAccount(){
        clickOnElement(buttonAccount);
    }
    public void enterFirstName(String firstName) {
        sendTextToElement(firstNameField, firstName);
    }

    public void enterLastName(String lastName) {
        sendTextToElement(lastNameField, lastName);
    }

    public void enterEmail(String email) {
        sendTextToElement(emailField, email);
    }

    public void enterTelephone(String telephone) {
        sendTextToElement(telephoneField, telephone);
    }

    public void enterAddress1(String address) {
        sendTextToElement(address1Field, address);
    }

    public void enterCity(String city) {
        sendTextToElement(cityField, city);
    }

    public void enterPostcode(String postcode) {
        sendTextToElement(postcodeField, postcode);
    }

    public void selectCountry(String country) {
        selectByVisibleTextFromDropDown(countryDropdown, country);
    }

    public void selectRegion(String region) {
        selectByVisibleTextFromDropDown(regionDropdown, region);
    }

    public void clickGuestContinue() {
        clickOnElement(continueButtonGuest);
    }

    public void enterComment(String comment){
        sendTextToElement(commentText,comment);
    }

    public void clickContinueShippingMethod(){
        clickOnElement(continueShippingMethod);
    }

    public void clickOnAgreeTerms(){
        clickOnElement(agreeTerms);
    }

    public void clickContinuePayment(){
        clickOnElement(paymentMethod);
    }

    public void clickOnConfirmCheckout(){
        clickOnElement(confirmCheckout);
    }

    public String getSuccessPlacedOrderMessage(){
        return getTextFromElement(orderPlacedMessage);
    }




}
