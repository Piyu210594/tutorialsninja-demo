package com.tutorialsninja.pages;

import com.tutorialsninja.utilities.Utility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

public class TopMenuPage extends Utility {

    @FindBy(css = "ul.nav.navbar-nav > li")
    List<WebElement> topMenuList;

    @FindBy(css = "a.see-all")
    List<WebElement> showAllLinks;

    public void selectMenu(String menuName) {
        for (WebElement menu : topMenuList) {
            String text = menu.getText().trim();
            if (text.equalsIgnoreCase(menuName)) {
                clickOnElement(menu.findElement(By.tagName("a")));
                break;
            }
        }
    }

    public void hoverOnTopMenu(String menuName) {

        for (WebElement menu : topMenuList) {

            if (menu.getText().trim().equalsIgnoreCase(menuName)) {

                WebElement mainLink = menu.findElement(By.tagName("a"));
                mouseHoverToElement(mainLink);
                break;
            }
        }

    }
    public void clickShowAllForMenu(String menuName) {

        for (WebElement menu : topMenuList) {

            String text = menu.findElement(By.tagName("a")).getText().trim();

            if (text.equalsIgnoreCase(menuName)) {

                // Wait for "Show All" to become visible
                WebElement showAll = menu.findElement(By.cssSelector("a.see-all"));
                waitForElementToBeClickable(showAll);

                // Click Show All
                clickOnElement(showAll);

                break;
            }
        }
    }

}


