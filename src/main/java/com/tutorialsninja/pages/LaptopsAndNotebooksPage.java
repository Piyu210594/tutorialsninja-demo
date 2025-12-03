package com.tutorialsninja.pages;

import com.tutorialsninja.utilities.Utility;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;
import org.testng.Assert;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class LaptopsAndNotebooksPage extends Utility {

    @CacheLookup
    @FindBy(xpath = " //a[normalize-space()='Laptops & Notebooks']")
    WebElement laptopsNotebooks;

    @CacheLookup
    @FindBy(xpath = "//a[normalize-space()='Show AllLaptops & Notebooks']")
    WebElement showAllLaptopsNotebooks;

    @CacheLookup
    @FindBy(xpath = "//h2[normalize-space()='Laptops & Notebooks']")
    WebElement laptopsNotebooksTitle;

    @CacheLookup
    @FindBy(id = "input-sort")
    WebElement sortHighToLow;

    @CacheLookup
    @FindBy(xpath = "//p[@class='price']")
    List<WebElement> productPrice;

    @FindBy(id = "input-sort")
    WebElement sortingSelector;

    @FindBy(xpath = "//img[@title='MacBook']")
    WebElement selectMacbook;

    @FindBy(linkText = "HP LP3065")
    WebElement selectHP;

    @FindBy(xpath = "//h1[normalize-space()='MacBook']")
    WebElement textTitleMacbook;

    @FindBy(xpath = "//h1[normalize-space()='HP LP3065']")
    WebElement textTitleHP;

    @FindBy(id = "button-cart")
    WebElement buttonAddToCart;

    @FindBy(xpath = "//div[@class='alert alert-success alert-dismissible']")
    WebElement addToCartSuccessMessage;

    @FindBy(linkText = "shopping cart")
    WebElement goToCart;



    public void setMouseHoverToLaptopsAndNotebooks() {
        mouseHoverToElement(laptopsNotebooks);
    }

    public void mouseHoverAndClickOnLaptopsAndNotebooks() {
        mouseHoverToElementAndClick(showAllLaptopsNotebooks);
    }

    public String getLaptopsNotebooksTitleText() {
        return getTextFromElement(laptopsNotebooksTitle);
    }

    public void selectPriceSorting(String sorting){
        selectByVisibleTextFromDropDown(sortingSelector, sorting);
    }

    public void verifyProductsPriceDisplayHighToLow() {
        // Wait briefly if needed (or use WebDriverWait for products to refresh)
        List<Double> actualPrices = new ArrayList<>();

        for (WebElement e : productPrice) {
            String priceText = e.getText().split("Ex Tax")[0].trim();
            double value = Double.parseDouble(priceText.replace("$", "").replace(",", ""));
            actualPrices.add(value);
        }

        // Create expected sorted list
        List<Double> expectedPrices = new ArrayList<>(actualPrices);
        expectedPrices.sort(Comparator.reverseOrder());

        Assert.assertEquals(actualPrices, expectedPrices, "Products are not sorted High → Low correctly.");
    }

    public void selectMacbook(){
        clickOnElement(selectMacbook);
    }

    public void selectHP() {
        clickOnElement(selectHP);
    }

    public String getMacbookTitle(){
        return getTextFromElement(textTitleMacbook);
    }

    public String getHPTitle(){
        return getTextFromElement(textTitleHP);
    }

    public void clickOnAddToCart(){
        clickOnElement(buttonAddToCart);
    }

    public String getSuccessMessageAddToCart() {
        return getTextFromElement(addToCartSuccessMessage);
    }

    public void goToCart(){
        clickOnElement(goToCart);
    }


}
