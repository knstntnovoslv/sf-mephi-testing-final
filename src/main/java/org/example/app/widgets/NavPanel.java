package org.example.app.widgets;

import org.example.driver.CustomAppDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class NavPanel extends DefaultAppWidget{

    public NavPanel(CustomAppDriver driver){
        super(driver);
    }

    public void openTableOfContent() {
        By by = By.id("org.wikipedia:id/page_toolbar_button_show_toc");
        appDriver.wait.until(ExpectedConditions.elementToBeClickable(by)).click();
    }

    public boolean isTableOfContentVisible() {
        By by = By.id("org.wikipedia:id/toc_list");
        return appDriver.wait.until(ExpectedConditions.elementToBeClickable(by)).isDisplayed();
    }
}
