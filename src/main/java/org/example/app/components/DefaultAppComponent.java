package org.example.app.components;

import org.example.driver.CustomAppDriver;

public class DefaultAppComponent {
    protected CustomAppDriver appDriver;

    protected DefaultAppComponent(CustomAppDriver appDriver) {
        this.appDriver = appDriver;
    }
}
