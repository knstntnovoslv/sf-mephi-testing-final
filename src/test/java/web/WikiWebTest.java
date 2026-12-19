package web;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.example.driver.CustomWebDriver;
import org.example.web.pages.WebPages;
import org.example.web.widgets.WebWidgets;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class WikiWebTest {
    private static final String BASE_URL = "https://ru.wikipedia.org/";

    private CustomWebDriver webDriver;
    private WebPages pages;
    private WebWidgets widgets;

    @BeforeMethod
    public void setup() {
        WebDriverManager.chromedriver().setup();
        webDriver = new CustomWebDriver();
        webDriver.driver.manage().window().maximize();
        webDriver.driver.get(BASE_URL);

        pages = new WebPages(webDriver);
        widgets = new WebWidgets(webDriver);
    }

    @Test
    public void testSearch() {
        String query = "Java";
        widgets.header.search(query);
        String articleTitle = pages.articlePage.getTitle();
        Assert.assertEquals(articleTitle, query);
    }

    @Test
    public void testNavigation() {
        widgets.navPanel.openMainPage();
        boolean isMainPage = pages.mainPage.isOpened();
        Assert.assertTrue(isMainPage);

        widgets.navPanel.openRandomArticle();
        boolean isArticlePage = pages.articlePage.isOpened();
        Assert.assertTrue(isArticlePage);
    }

    @Test
    public void testSignIn() {
        widgets.header.signIn();
        pages.signInPage.fillName("username");
        pages.signInPage.fillPassword("password");
        pages.signInPage.signIn();
        boolean isWrongCredentials = pages.signInPage.isWrongCredentials();
        Assert.assertTrue(isWrongCredentials);
    }

    @Test
    public void testArticleLoaded() {
        widgets.navPanel.openRandomArticle();
        boolean isArticlePage = pages.articlePage.isOpened();
        Assert.assertTrue(isArticlePage);

        String articleTitle = pages.articlePage.getTitle();
        Assert.assertNotNull(articleTitle);
    }

    @AfterMethod
    public void quit() {
        if (webDriver != null) {
            webDriver.driver.quit();
        }
    }

}
