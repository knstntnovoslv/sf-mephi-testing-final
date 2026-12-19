package app;

import org.example.app.pages.AppPages;
import org.example.app.widgets.AppWidgets;
import org.example.driver.CustomAppDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class WikiAppTest {

    private CustomAppDriver appDriver;
    private AppPages pages;
    private AppWidgets widgets;

    @BeforeMethod
    public void setup() throws Exception {
        appDriver = new CustomAppDriver();
        pages = new AppPages(appDriver);
        widgets = new AppWidgets(appDriver);
    }

    @AfterMethod
    public void quit() {
        if (appDriver != null) {
            appDriver.driver.quit();
        }
    }

    @Test
    public void searchBlockIsVisible() {
        boolean isVisible = pages.mainPage.isSearchVisible();
        Assert.assertTrue(isVisible);
    }

    @Test
    public void testSearch() {
        String query = "Java";
        pages.mainPage.search(query);
        String title = pages.articlePage.getTitle();
        Assert.assertEquals(title, query);
    }

    @Test
    public void testArticleNavPanel() {
        String query = "Java";
        pages.mainPage.search(query);
        widgets.navPanel.openTableOfContent();
        boolean isOpened = widgets.navPanel.isTableOfContentVisible();
        Assert.assertTrue(isOpened);
    }
}
