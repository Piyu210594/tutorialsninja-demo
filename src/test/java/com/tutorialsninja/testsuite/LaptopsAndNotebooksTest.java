package com.tutorialsninja.testsuite;

import com.tutorialsninja.customlisteners.CustomListeners;
import com.tutorialsninja.pages.*;
import com.tutorialsninja.testbase.TestBase;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import resources.testdata.TestData;

@Listeners(CustomListeners.class)

public class LaptopsAndNotebooksTest extends TestBase {
    HomePage homePage;
    TopMenuPage topMenuPage;
    LaptopsAndNotebooksPage laptopsAndNotebooksPage;
    ShoppingCartPage shoppingCartPage;
    CheckoutPage checkoutPage;

    @BeforeMethod(alwaysRun = true)
    public void inIt() {
        homePage = new HomePage();
        topMenuPage = new TopMenuPage();
        laptopsAndNotebooksPage = new LaptopsAndNotebooksPage();
        shoppingCartPage = new ShoppingCartPage();
        checkoutPage = new CheckoutPage();
    }

    @Test(groups = {"sanity", "regression"})
    public void verifyProductsPriceDisplayHighToLowSuccessfully() {
        topMenuPage.hoverOnTopMenu("Laptops & Notebooks");
        topMenuPage.clickShowAllForMenu("Laptops & Notebooks");
        laptopsAndNotebooksPage.selectPriceSorting("Price (High > Low)");
        laptopsAndNotebooksPage.verifyProductsPriceDisplayHighToLow();
    }

    @Test(dataProvider = "orderTestData", dataProviderClass = TestData.class,groups = {"smoke", "regression"})
    public void verifyThatUserPlaceOrderSuccessfully(String firstName, String lastName,
                                                     String email, String telephone,
                                                     String address, String city,
                                                     String postcode, String country,
                                                     String region, String comment) {
        topMenuPage.hoverOnTopMenu("Laptops & Notebooks");
        topMenuPage.clickShowAllForMenu("Laptops & Notebooks");
        laptopsAndNotebooksPage.selectPriceSorting("Price (High > Low)");
        laptopsAndNotebooksPage.selectHP();
        verifyText(laptopsAndNotebooksPage.getHPTitle(), "HP LP3065");
        laptopsAndNotebooksPage.clickOnAddToCart();
        verifyIncludeText(laptopsAndNotebooksPage.getSuccessMessageAddToCart(), "Success: You have added HP LP3065 to your shopping cart!");
        laptopsAndNotebooksPage.goToCart();
        verifyIncludeText(shoppingCartPage.getHPTextCart(), "HP LP3065");
        shoppingCartPage.updateProductQuantity("2");
        shoppingCartPage.refreshProductQuantity();
        verifyIncludeText(shoppingCartPage.getUpdateQuantitySuccessMessage(), "Success: You have modified your shopping cart!");
        verifyText(shoppingCartPage.getTotalAmount(), "$244.00");
        shoppingCartPage.clickCheckout();
        checkoutPage.clickOnCheckOutAsaGuest();
        checkoutPage.clickAccount();
        checkoutPage.enterFirstName(firstName);
        checkoutPage.enterLastName(lastName);
        checkoutPage.enterEmail(email);
        checkoutPage.enterTelephone(telephone);
        checkoutPage.enterAddress1(address);
        checkoutPage.enterCity(city);
        checkoutPage.enterPostcode(postcode);
        checkoutPage.selectCountry(country);
        checkoutPage.selectRegion(region);
        checkoutPage.clickGuestContinue();
        checkoutPage.enterComment(comment);
        checkoutPage.clickContinueShippingMethod();
        checkoutPage.clickOnAgreeTerms();
        checkoutPage.clickContinuePayment();
        checkoutPage.clickOnConfirmCheckout();
        verifyText(checkoutPage.getSuccessPlacedOrderMessage(), "Your order has been placed!");
    }


}
