package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import base.BaseTest;
import pages.TAMUTPage;

public class TestCase2 extends BaseTest {

    @Test
    public void verifyComputerScienceSearch() {

        WebDriverWait wait = new WebDriverWait(
            driver, Duration.ofSeconds(20)
        );

        TAMUTPage page = new TAMUTPage(driver);

        System.out.println("STEP 1: Searching Computer Science");
        page.search("Computer Science");

        System.out.println("STEP 2: Checking search result");

        Assert.assertTrue(
            page.isLinkDisplayed("Computer Science"),
            "Computer Science search result was not found"
        );

        System.out.println("STEP 3: Opening department result");

        page.clickFirstComputerScienceResult();

        wait.until(ExpectedConditions.urlContains(
            "/academic-programs/computer-science/"
        ));

        System.out.println("CURRENT URL: " + driver.getCurrentUrl());
        System.out.println("PAGE TITLE: " + driver.getTitle());

        // STEP 4: Check department links
        System.out.println("STEP 4: Checking department links");

        String[] departmentLinks = {
            "Accreditation",
            "Faculty",
            "Program Requirements"
        };

        for (String linkText : departmentLinks) {

            WebElement link = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//a[normalize-space(.)='" + linkText + "']")
                )
            );

            Assert.assertTrue(
                link.isDisplayed(),
                linkText + " link not found"
            );

            System.out.println("FOUND: " + linkText);
        }

        // STEP 5: Open Visit Us page
        System.out.println("STEP 5: Opening Visit Us");

        driver.get("https://tamut.edu/visit/index.html");

        wait.until(ExpectedConditions.urlContains("/visit/"));

        System.out.println("CURRENT URL: " + driver.getCurrentUrl());
        System.out.println("PAGE TITLE: " + driver.getTitle());

        // STEP 6: Verify Visit Us page
        System.out.println("STEP 6: Checking Visit Us page");

        wait.until(ExpectedConditions.titleContains("Visit"));

        Assert.assertTrue(
            driver.getCurrentUrl().contains("/visit/"),
            "Visit Us page did not open"
        );

        Assert.assertTrue(
            driver.getTitle().toLowerCase().contains("visit"),
            "Visit Us page title was not found"
        );

        System.out.println("Visit Us page opened successfully!");

        // Print available links
        System.out.println("========== VISIT US PAGE LINKS ==========");

        driver.findElements(By.tagName("a")).forEach(link -> {
            System.out.println(
                "TEXT: [" + link.getText() +
                "] | URL: " + link.getAttribute("href")
            );
        });

        System.out.println("==========================================");

        System.out.println("TEST CASE 2 PASSED");
    }
}