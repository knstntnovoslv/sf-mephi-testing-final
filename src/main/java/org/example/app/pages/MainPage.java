package org.example.app.pages;

import org.example.app.components.TextInput;
import org.example.driver.CustomAppDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;


public class MainPage extends DefaultAppPage {
    private final TextInput textInput;

    public MainPage(CustomAppDriver driver) {
        super(driver);
        textInput = new TextInput(driver);
    }

    public boolean isSearchVisible() {
        try {
            By by = By.id("org.wikipedia.alpha:id/search_container");
            Thread.sleep(2000);
            return appDriver.driver.findElement(by).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public void search(String query) {
        textInput.fillWithSubmit("org.wikipedia.alpha:id/search_container", query);
        By articleLocator = By.id("org.wikipedia.alpha:id/page_list_item_title");
        appDriver.wait.until(ExpectedConditions.visibilityOfElementLocated(articleLocator)).click();
    }
}
