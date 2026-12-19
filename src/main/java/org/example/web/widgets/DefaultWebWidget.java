package org.example.web.widgets;

import org.example.driver.CustomWebDriver;

public class DefaultWebWidget {
    protected final CustomWebDriver webDriver;

    public DefaultWebWidget(CustomWebDriver webDriver) {
        this.webDriver = webDriver;
    }
}
