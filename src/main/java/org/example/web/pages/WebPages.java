package org.example.web.pages;

import org.example.driver.CustomWebDriver;

public class WebPages {
    public final ArticlePage articlePage;
    public final MainPage mainPage;
    public final SignInPage signInPage;

    public WebPages(CustomWebDriver webDriver) {
        articlePage = new ArticlePage(webDriver);
        mainPage = new MainPage(webDriver);
        signInPage = new SignInPage(webDriver);
    }
}
