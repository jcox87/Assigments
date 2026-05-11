package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class HomePage {
    private Page page;

    private Locator ianaLogo;
    private Locator domainButton;
    private Locator protocolsButton;
    private Locator numbersButton;
    private Locator aboutButton;

    public HomePage(Page page){
        this.page = page;

        ianaLogo = page.getByAltText("Homepage");
        domainButton =  page.locator("//div[@class='navigation']//a[text()='Domains']");
        protocolsButton = page.locator("//div[@class='navigation']//a[text()='Protocols']");
        numbersButton = page.locator("//div[@class='navigation']//a[text()='Numbers']");
        aboutButton = page.locator("//div[@class='navigation']//a[text()='About']");
    }

    public Locator getianaLogo() { return ianaLogo; }
    public Locator getdomainButton() { return domainButton; }
    public Locator getprotocolsButton() { return protocolsButton; }
    public Locator getnumbersButton() { return numbersButton; }
    public Locator getaboutButton() { return aboutButton; }

    //Method to Handle Navigation Menu
    public void navigationMenu(String menu){

        switch(menu.toUpperCase()){

            case "DOMAINS":
                domainButton.click();
                break;

            case "PROTOCOLS":
                protocolsButton.click();
                break;

            case "NUMBERS":
                numbersButton.click();
                break;

            case "ABOUT":
                aboutButton.click();
                break;

            default:
                System.out.println("Invalid");

        }
        System.out.println("User click the "+menu+" Button");

    }
}
