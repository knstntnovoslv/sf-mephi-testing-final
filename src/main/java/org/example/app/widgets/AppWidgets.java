package org.example.app.widgets;

import org.example.driver.CustomAppDriver;

public class AppWidgets {
    public final NavPanel navPanel;

    public AppWidgets(CustomAppDriver driver) {
        navPanel = new NavPanel(driver);
    }
}
