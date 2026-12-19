package org.example.app.pages;

import org.example.driver.CustomAppDriver;

public class AppPages {
    public final MainPage mainPage;
    public final ArticlePage articlePage;

    public AppPages(CustomAppDriver driver) {
        mainPage = new MainPage(driver);
        articlePage = new ArticlePage(driver);
    }
}
