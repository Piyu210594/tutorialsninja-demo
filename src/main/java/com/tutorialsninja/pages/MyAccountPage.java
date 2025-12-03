package com.tutorialsninja.pages;

import com.tutorialsninja.utilities.Utility;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;

import java.util.List;

public class MyAccountPage extends Utility {


    @FindBy(xpath = "//span[normalize-space()='My Account']")
    WebElement myAccountTab;


    @FindBy(xpath = "//ul[@class='dropdown-menu dropdown-menu-right']//a")
    List<WebElement> accountOptions;

    @CacheLookup
    @FindBy(xpath = "//span[contains(text(),'My Account')]")
    WebElement myAccountLink;

    @CacheLookup
    @FindBy(xpath = "//h1[contains(text(),'Register Account')]")
    WebElement registerText;

    @FindBy(xpath = "//h2[normalize-space()='My Account']")
    WebElement myAccountText;

    @CacheLookup
    @FindBy(xpath = "//h2[normalize-space()='Returning Customer']")
    WebElement loginPageText;

    @CacheLookup
    @FindBy(xpath = "//h1[contains(text(),'Account Logout')]")
    WebElement logoutMessage;

    @CacheLookup
    @FindBy(xpath = "//a[contains(text(),'Continue')]")
    WebElement continueButton;



    /**
     * Click on My Account tab
     */
    public void clickOnMyAccountTab() {
        clickOnElement(myAccountTab);
    }

    /**
     * Select ANY option from My Account dropdown (Login, Register, Logout)
     */
    public void selectMyAccountOptions(String option) {
        for (WebElement op : accountOptions) {
            if (op.getText().equalsIgnoreCase(option)) {
                op.click();
                break;
            }
        }
    }

    public String getRegisterText(){
        return getTextFromElement(registerText);
    }
    public String getLoginText(){
        return getTextFromElement(loginPageText);
    }
    public String getMyAccountText(){
        return getTextFromElement(myAccountText);
    }
    public String getLogoutMessage() {
        return getTextFromElement(logoutMessage);
    }

    public void clickLogoutContinue() {
        clickOnElement(continueButton);
    }

}
