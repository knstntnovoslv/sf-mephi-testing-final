package org.example.web.pages;

import org.example.driver.CustomWebDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;


public class MainPage extends DefaultWebPage {
    public MainPage(CustomWebDriver webDriver) {
        super(webDriver);
    }

    public boolean isOpened() {
        try {
            By by = By.className("main-block");
            WebElement welcomeBlock = webDriver.wait.until(ExpectedConditions.visibilityOfElementLocated(by));
            return welcomeBlock.isDisplayed();
        } catch (Exception e) {
            return false;
        }

    }
}
