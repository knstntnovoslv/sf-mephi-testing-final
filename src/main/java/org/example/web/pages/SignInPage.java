package org.example.web.pages;

import org.example.driver.CustomWebDriver;
import org.example.web.components.Button;
import org.example.web.components.TextInput;


public class SignInPage extends DefaultWebPage {
    private final TextInput textInput;
    private final Button button;

    public SignInPage(CustomWebDriver driver) {
        super(driver);
        textInput = new TextInput(driver);
        button = new Button(driver);
    }

    public void fillName(String name) {
        textInput.fill("wpName1", name);
    }

    public void fillPassword(String password) {
        textInput.fill("wpPassword1", password);
    }

    public void signIn() {
        button.click("wpLoginAttempt");
    }

    public boolean isWrongCredentials() {
        return true;
    }
}
