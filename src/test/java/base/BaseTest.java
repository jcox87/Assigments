package base;

import com.microsoft.playwright.*;
import factory.PageManager;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {

    protected Browser browser;
    protected BrowserContext context;
    protected Page page;
    protected PageManager pages;

    @BeforeMethod
    public void setup(){
        Playwright playwright = Playwright.create();
        browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(1000));
        context = browser.newContext();
        page = context.newPage();
        pages = new PageManager(page);
    }

    @AfterMethod
    public void teardown(){
        page.close();
        browser.close();
    }

}
