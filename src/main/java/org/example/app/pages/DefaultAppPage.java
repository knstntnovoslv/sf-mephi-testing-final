package org.example.app.pages;

import org.example.driver.CustomAppDriver;

public class DefaultAppPage {
    protected CustomAppDriver appDriver;

    protected DefaultAppPage(CustomAppDriver appDriver) {
        this.appDriver = appDriver;
    }
}
