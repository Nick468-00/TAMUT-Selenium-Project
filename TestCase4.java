package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import base.BaseTest;

public class TestCase4 extends BaseTest {

    @Test
    public void verifyWomenForAMTexarkanaSearch() {

        WebDriverWait wait = new WebDriverWait(
            driver, Duration.ofSeconds(20)
        );

        System.out.println("STEP 1: Opening Texas A&M Texarkana");

        driver.get("https://tamut.edu/index.html");

        wait.until(
            ExpectedConditions.titleContains("Texas A&M")
        );

        System.out.println("PAGE TITLE: " + driver.getTitle());

        System.out.println("STEP 2: Searching Women for A&M Texarkana");

        WebElement searchBox = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("input[type='search']")
            )
        );

        searchBox.clear();
        searchBox.sendKeys("Women for A&M Texarkana");
        searchBox.submit();

        wait.until(
            ExpectedConditions.urlContains("/search/index.html")
        );

        System.out.println("STEP 3: Checking search results");

        // Actual search result title found in your output
        By womenResult = By.xpath(
            "//a[contains(@href,'/alumni/wam/index.html')" +
            " and contains(normalize-space(.)," +
            "'Women for A&M Texarkana')]"
        );

        WebElement result = wait.until(
            ExpectedConditions.elementToBeClickable(womenResult)
        );

        Assert.assertTrue(
            result.isDisplayed(),
            "Women for A&M Texarkana search result was not found"
        );

        System.out.println("FOUND: Women for A&M Texarkana");

        System.out.println("STEP 4: Opening Women for A&M Texarkana");

        result.click();

        wait.until(
            ExpectedConditions.urlContains("/alumni/wam/")
        );

        System.out.println("CURRENT URL: " + driver.getCurrentUrl());
        System.out.println("PAGE TITLE: " + driver.getTitle());

        Assert.assertTrue(
            driver.getCurrentUrl().contains("/alumni/wam/"),
            "Women for A&M Texarkana page did not open"
        );

        System.out.println("STEP 5: Verifying destination page");

        Assert.assertTrue(
            driver.getTitle().toLowerCase().contains("women"),
            "Women for A&M Texarkana page title was not found"
        );

        System.out.println("Women for A&M Texarkana page opened successfully!");

        System.out.println("========== PAGE LINKS ==========");

        driver.findElements(By.tagName("a")).forEach(link -> {
            System.out.println(
                "TEXT: [" + link.getText() +
                "] | URL: " + link.getAttribute("href")
            );
        });

        System.out.println("================================");

        System.out.println("TEST CASE 4 PASSED");
    }
}