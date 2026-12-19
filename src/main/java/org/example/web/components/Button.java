package org.example.web.components;

import org.example.driver.CustomWebDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class Button extends DefaultComponent {
    public Button(CustomWebDriver driver) {
        super(driver);
    }

    public void click(String id) {
        By by = By.id(id);
        WebElement button = webDriver.wait.until(ExpectedConditions.visibilityOfElementLocated(by));
        button.click();
    }
}
