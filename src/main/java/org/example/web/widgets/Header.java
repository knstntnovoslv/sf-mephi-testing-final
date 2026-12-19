package org.example.web.widgets;

import org.example.driver.CustomWebDriver;
import org.example.web.components.Button;
import org.example.web.components.TextInput;

public class Header extends DefaultWebWidget {
    private final TextInput textInput;
    private final Button button;

    public Header(CustomWebDriver webDriver) {
        super(webDriver);
        textInput = new TextInput(webDriver);
        button = new Button(webDriver);
    }

    public void signIn() {
        button.click("pt-login");
    }

    public void search(String query) {
        textInput.fillWithSubmit("searchInput", query);
    }
}
