package Tests;

import base.BaseTest;
import com.microsoft.playwright.assertions.PlaywrightAssertions;
import org.testng.Assert;
import org.testng.annotations.Test;


public class Test1 extends BaseTest {

    @Test
    public void PageValidation(){

        page.navigate("https://example.com/");
        String title = page.title();

        //Validate Page Title
        Assert.assertTrue(title.contains("Example"));
        PlaywrightAssertions.assertThat(page).hasTitle("Example Domain");

    }

    @Test
    public void LearnMoreLink(){

        page.navigate("https://example.com/");

        page.getByText("Learn more").click();

        //Validate user land on correct Page
        Assert.assertTrue(page.url().contains("/example-domains"));

    }

    @Test
    public void NavigationTest(){

        page.navigate("https://example.com/");

        page.getByText("Learn more").click();

        Assert.assertTrue(pages.homePage().getianaLogo().isVisible());

        pages.homePage().getdomainButton().click();
        PlaywrightAssertions.assertThat(page).hasTitle("Domain Name Services");
        Assert.assertTrue(page.url().contains("/domains"));

        pages.homePage().getprotocolsButton().click();
        PlaywrightAssertions.assertThat(page).hasTitle("Protocol Registries");

        pages.homePage().getnumbersButton().click();
        PlaywrightAssertions.assertThat(page).hasTitle("Number Resources");
        Assert.assertTrue(page.url().contains("/numbers"));

        pages.homePage().getaboutButton().click();
        PlaywrightAssertions.assertThat(page).hasTitle("About us");
        Assert.assertTrue(page.url().contains("/about"));


    }

    @Test
    public void NavigationMethodTest(){

        page.navigate("https://example.com/");

        page.getByText("Learn more").click();

        pages.homePage().navigationMenu("numbers");
        PlaywrightAssertions.assertThat(page).hasTitle("Number Resources");
        Assert.assertTrue(page.url().contains("/numbers"));

        pages.homePage().navigationMenu("domains");
        PlaywrightAssertions.assertThat(page).hasTitle("Domain Name Services");
        Assert.assertTrue(page.url().contains("/domains"));


    }

}
