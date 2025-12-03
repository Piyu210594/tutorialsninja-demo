package com.tutorialsninja.testsuite;

import com.tutorialsninja.customlisteners.CustomListeners;
import com.tutorialsninja.pages.DesktopsPage;
import com.tutorialsninja.pages.HomePage;
import com.tutorialsninja.testbase.TestBase;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(CustomListeners.class)
public class DesktopsTest extends TestBase {
    HomePage homePage;
    DesktopsPage desktopsPage;

    @BeforeMethod(alwaysRun = true)
    public void inIt() {
        homePage = new HomePage();
        desktopsPage = new DesktopsPage();
    }


    @Test(groups = {"regression", "sanity"})
    public void verifyProductArrangeInAlphabeticalOrder() {

        desktopsPage.hoverOnDesktopsTab();
        desktopsPage.clickShowAllDesktops();
        desktopsPage.verifyProductsSortedZToA();
    }

    @Test(groups = {"regression", "smoke"})
    public void verifyProductAddedToShoppingCartSuccessfully() {
        desktopsPage.hoverOnCurrency();
        desktopsPage.selectPoundSterling();
        desktopsPage.hoverOnDesktopsTab();
        desktopsPage.clickShowAllDesktops();
        desktopsPage.sortProductsAToZ();
        desktopsPage.clickOnHPLP3065();
        desktopsPage.selectDeliveryDate("2024", "November", "27");
        desktopsPage.enterQuantity("1");
        desktopsPage.clickAddToCart();
        String actualMessage = desktopsPage.getSuccessMessage();
        String expectedMessage = "Success: You have added HP LP3065 to your shopping cart!";
        verifyIncludeText(actualMessage, expectedMessage);
        desktopsPage.clickShoppingCartLink();
        actualMessage = desktopsPage.getShoppingCartTitle();
        expectedMessage = "Shopping Cart";
        verifyIncludeText(actualMessage, expectedMessage);
    }

}
