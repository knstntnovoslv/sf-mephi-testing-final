package org.example.web.pages;

import org.example.driver.CustomWebDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;


public class ArticlePage extends DefaultWebPage {
    public ArticlePage(CustomWebDriver driver) {
        super(driver);
    }

    public String getTitle() {
        By by = By.className("mw-page-title-main");
        WebElement title = webDriver.wait.until(ExpectedConditions.visibilityOfElementLocated(by));
        return title.getText();
    }

    public boolean isOpened() {
        String title = getTitle();
        return title != null && !title.isEmpty();
    }
}
