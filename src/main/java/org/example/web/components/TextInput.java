package org.example.web.components;

import org.example.driver.CustomWebDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class TextInput extends DefaultComponent {
    public TextInput(CustomWebDriver driver) {
        super(driver);
    }

    public void fill(String id, String text) {
        By by = By.id(id);
        WebElement searchInput = webDriver.wait.until(ExpectedConditions.visibilityOfElementLocated(by));
        searchInput.sendKeys(text);
    }

    public void fillWithSubmit(String id, String text) {
        By by = By.id(id);
        WebElement searchInput = webDriver.wait.until(ExpectedConditions.visibilityOfElementLocated(by));
        searchInput.sendKeys(text);
        searchInput.submit();
    }
}
