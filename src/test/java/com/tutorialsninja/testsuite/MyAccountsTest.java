package com.tutorialsninja.testsuite;

import com.tutorialsninja.customlisteners.CustomListeners;
import com.tutorialsninja.pages.HomePage;
import com.tutorialsninja.pages.LoginPage;
import com.tutorialsninja.pages.MyAccountPage;
import com.tutorialsninja.pages.RegisterPage;
import com.tutorialsninja.testbase.TestBase;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(CustomListeners.class)

public class MyAccountsTest extends TestBase {

    HomePage homePage;
    MyAccountPage myAccountPage;
    RegisterPage registerPage;
    LoginPage loginPage;

    @BeforeMethod(alwaysRun = true)
    public void inIt() {
        homePage = new HomePage();
        myAccountPage = new MyAccountPage();
        registerPage = new RegisterPage();
        loginPage = new LoginPage();
    }

    @Test(groups = {"smoke", "sanity", "regression"})
    public void verifyUserShouldNavigateToRegisterPageSuccessfully() {
        myAccountPage.clickOnMyAccountTab();
        myAccountPage.selectMyAccountOptions("Register");
        // Verify text “Register Account”
        String actual = myAccountPage.getRegisterText();
        String expected = "Register Account";
        verifyText(actual, expected);
    }

    @Test(groups = {"smoke", "sanity", "regression"})
    public void verifyUserShouldNavigateToLoginPageSuccessfully() {
        myAccountPage.clickOnMyAccountTab();
        myAccountPage.selectMyAccountOptions("Login");
        String actual = myAccountPage.getLoginText();
        String expected = "Returning Customer";
        verifyText(actual, expected);
    }

    @Test(groups = {"sanity", "regression"})
    public void verifyThatUserRegisterAccountSuccessfully(String firstName, String lastName,
                                                          String telephone, String password,
                                                          String confirmPassword) {
        myAccountPage.clickOnMyAccountTab();
        registerPage.enterFirstName(firstName);
        registerPage.enterLastName(lastName);
        String uniqueEmail = "User" + System.currentTimeMillis() + "@gmail.com";
        registerPage.enterEmail(uniqueEmail);
        registerPage.enterTelephone(telephone);
        registerPage.enterPassword(password);
        registerPage.enterConfirmPassword(confirmPassword);
        registerPage.clickSubscribeYes();
        registerPage.clickPrivacyPolicy();
        registerPage.clickContinue();
        verifyText(registerPage.getSuccessMessage(), "Your Account Has Been Created!");
        registerPage.clickFinalContinue();
        myAccountPage.clickOnMyAccountTab();
        myAccountPage.selectMyAccountOptions("Logout");
        verifyText(myAccountPage.getLogoutMessage(), "Account Logout");
        myAccountPage.clickLogoutContinue();

    }

    @Test(groups = {"smoke", "regression"})
    public void verifyThatUserShouldLoginAndLogoutSuccessfully() {

        myAccountPage.clickOnMyAccountTab();
        myAccountPage.selectMyAccountOptions("Login");
        loginPage.enterEmail("test12_34@gmail.com");
        loginPage.enterPassword("Piyu123");
        loginPage.clickLogin();
        verifyText(myAccountPage.getMyAccountText(), "My Account");
        myAccountPage.clickOnMyAccountTab();
        myAccountPage.selectMyAccountOptions("Logout");
        verifyText(loginPage.getLogoutText(), "Account Logout");
        loginPage.clickContinue();
    }

}
