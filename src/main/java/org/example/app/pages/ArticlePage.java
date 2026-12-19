package org.example.app.pages;

import org.example.driver.CustomAppDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class ArticlePage extends DefaultAppPage {
    public ArticlePage(CustomAppDriver driver) {
        super(driver);
    }

    public String getTitle() {
        WebElement title = appDriver.wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//android.widget.TextView[1]")));
        return title.getText();
    }
}
