package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.TAMUTPage;

public class TestCase1 extends BaseTest {

    @Test
    public void verifyVisitUsPage() {

        TAMUTPage page = new TAMUTPage(driver);

        page.hoverMenu("About");
        page.clickLink("Visit Us");

        Assert.assertTrue(
            page.isLinkDisplayed("Upcoming Events"),
            "Upcoming Events link is missing"
        );

        Assert.assertTrue(
            page.isLinkDisplayed("Schedule a Campus Tour"),
            "Schedule a Campus Tour link is missing"
        );

        Assert.assertTrue(
            page.isLinkDisplayed("Virtual Tour"),
            "Virtual Tour link is missing"
        );

        Assert.assertTrue(
            driver.getTitle().contains("Visit Us"),
            "Page title does not contain Visit Us"
        );
    }
}