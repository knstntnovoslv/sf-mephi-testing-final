package org.example.web.widgets;

import org.example.driver.CustomWebDriver;
import org.example.web.components.Button;

public class NavPanel extends DefaultWebWidget {
    private final Button button;

    public NavPanel(CustomWebDriver webDriver) {
        super(webDriver);
        button = new Button(webDriver);
    }

    public void openMainPage() {
        button.click("n-mainpage-description");
    }

    public void openRandomArticle() {
        button.click("n-randompage");
    }
}
