package com.tutorialsninja.pages;

import com.tutorialsninja.utilities.Utility;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;

public class ComponentsPage extends Utility {

    @CacheLookup
    @FindBy(xpath = "//a[normalize-space()='Components']")
    WebElement mouseHoverToComponents;

    @CacheLookup
    @FindBy(xpath = "//a[normalize-space()='Show AllComponents']]")
    WebElement showAllComponents;

    @CacheLookup
    @FindBy(xpath = "//a[normalize-space()='Show AllComponents']")
    WebElement componentsTitle;

    @CacheLookup
    @FindBy(xpath = "//h2[normalize-space()='Components']")
    WebElement componentText;

    public void setMouseHoverToComponents() {
        mouseHoverToElement(mouseHoverToComponents);
    }

    public void clickOnShowAllComponents() {
        mouseHoverToElementAndClick(showAllComponents);
    }

    public String getComponentsTitleText() {
        return getTextFromElement(componentText);
    }


}
