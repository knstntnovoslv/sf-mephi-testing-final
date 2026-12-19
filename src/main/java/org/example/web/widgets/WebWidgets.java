package org.example.web.widgets;

import org.example.driver.CustomWebDriver;

public class WebWidgets {
    public final Header header;
    public final NavPanel navPanel;

    public WebWidgets(CustomWebDriver webDriver) {
        header = new Header(webDriver);
        navPanel = new NavPanel(webDriver);
    }
}
