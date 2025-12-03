package com.tutorialsninja.pages;

import com.tutorialsninja.utilities.Utility;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ShoppingCartPage extends Utility {

    @FindBy(linkText = "MacBook")
    WebElement addToCartMacbookText;

    @FindBy(linkText = "HP LP3065")
    WebElement getAddToCartHPText;

    @FindBy(css = "input[value='1']")
    WebElement productQuantity;

    @FindBy(xpath = "//i[@class='fa fa-refresh']")
    WebElement updateQuantity;

    @FindBy(xpath = "//div[@class='alert alert-success alert-dismissible']")
    WebElement updateQuantityMessage;

    @FindBy(xpath = "//tbody//tr//td[6]")
    WebElement totalPrice;

    @FindBy(linkText = "Checkout")
    WebElement checkoutLink;



    public String getMacbookTextCart(){
        return getTextFromElement(addToCartMacbookText);
    }

    public String getHPTextCart() {
        return getTextFromElement(getAddToCartHPText);
    }

    public void updateProductQuantity(String quantity){
        productQuantity.clear();
        sendTextToElement(productQuantity,quantity);
    }

    public void refreshProductQuantity(){
        clickOnElement(updateQuantity);
    }

    public String getUpdateQuantitySuccessMessage(){
        return getTextFromElement(updateQuantityMessage);
    }

    public String getTotalAmount() {
        return getTextFromElement(totalPrice);
    }

    public void clickCheckout(){
        clickOnElement(checkoutLink);
    }





}


