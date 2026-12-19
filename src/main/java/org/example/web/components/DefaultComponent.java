package org.example.web.components;

import org.example.driver.CustomWebDriver;

public class DefaultComponent {
    protected final CustomWebDriver webDriver;

    public DefaultComponent(CustomWebDriver webDriver) {
        this.webDriver = webDriver;
    }
}
