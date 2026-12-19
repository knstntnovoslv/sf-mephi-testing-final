package org.example.web.pages;

import org.example.driver.CustomWebDriver;

public class DefaultWebPage {
    protected final CustomWebDriver webDriver;

    public DefaultWebPage(CustomWebDriver webDriver) {
        this.webDriver = webDriver;
    }
}
