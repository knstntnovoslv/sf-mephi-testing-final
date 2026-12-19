package org.example.app.components;

import org.example.driver.CustomAppDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class TextInput extends DefaultAppComponent {
    public TextInput(CustomAppDriver driver) {
        super(driver);
    }

    public void fillWithSubmit(String id, String text) {
        By by = By.id(id);
        WebElement searchInput = appDriver.wait.until(ExpectedConditions.visibilityOfElementLocated(by));
        searchInput.sendKeys(text);
        searchInput.submit();
    }
}
