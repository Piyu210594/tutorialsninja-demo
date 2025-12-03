package com.tutorialsninja.testsuite;

import com.tutorialsninja.customlisteners.CustomListeners;
import com.tutorialsninja.pages.ComponentsPage;
import com.tutorialsninja.pages.DesktopsPage;
import com.tutorialsninja.pages.LaptopsAndNotebooksPage;
import com.tutorialsninja.pages.TopMenuPage;
import com.tutorialsninja.testbase.TestBase;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(CustomListeners.class)

public class TopMenuTest extends TestBase {

    TopMenuPage topMenuPage;
    DesktopsPage desktopsPage;
    ComponentsPage componentsPage;
    LaptopsAndNotebooksPage laptopsAndNotebooksPage;

    @BeforeMethod(alwaysRun = true)
    public void inIt() {
        topMenuPage = new TopMenuPage();
        desktopsPage = new DesktopsPage();
        componentsPage = new ComponentsPage();
        laptopsAndNotebooksPage = new LaptopsAndNotebooksPage();
    }

    @Test(groups = {"smoke", "regression"})
    public void verifyUserShouldNavigateToDesktopsPageSuccessfully(){
        topMenuPage.hoverOnTopMenu("Desktops");
        topMenuPage.clickShowAllForMenu("Desktops");
        verifyText(desktopsPage.getDesktopText(), "Desktops");
    }
    @Test(groups = {"smoke", "regression"})
    public void verifyUserShouldNavigateToLaptopsAndNotebooksPageSuccessfully() {
        topMenuPage.hoverOnTopMenu("Laptops & Notebooks");
        topMenuPage.clickShowAllForMenu("Laptops & Notebooks");
        verifyText(laptopsAndNotebooksPage.getLaptopsNotebooksTitleText(), "Laptops & Notebooks");
    }
    @Test(groups = {"smoke", "regression"})
    public void verifyUserShouldNavigateToComponentsPageSuccessfully(){
        topMenuPage.hoverOnTopMenu("Components");
        topMenuPage.clickShowAllForMenu("Components");
        verifyText(componentsPage.getComponentsTitleText(), "Components");
    }


}
