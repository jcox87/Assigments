package factory;

import com.microsoft.playwright.Page;
import pages.HomePage;

public class PageManager {

    private final Page page;

    public PageManager(Page page) {
        this.page = page;
    }

    public HomePage homePage(){
        return new HomePage(page);
    }

}
