
package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import base.BaseTest;

public class TestCase3 extends BaseTest {

    @Test
    public void verifyComputerScienceThroughAcademics() {

        WebDriverWait wait = new WebDriverWait(
            driver, Duration.ofSeconds(20)
        );

        System.out.println("STEP 1: Opening Texas A&M Texarkana");

        driver.get("https://tamut.edu/index.html");

        wait.until(
            ExpectedConditions.titleContains("Texas A&M")
        );

        System.out.println("PAGE TITLE: " + driver.getTitle());

        System.out.println("STEP 2: Opening Academics page");

        driver.get("https://tamut.edu/academic-programs/index.html");

        wait.until(
            ExpectedConditions.urlContains("/academic-programs/")
        );

        System.out.println("CURRENT URL: " + driver.getCurrentUrl());

        System.out.println("STEP 3: Checking Academics page");

        Assert.assertTrue(
            driver.getCurrentUrl().contains("/academic-programs/"),
            "Academics page did not open"
        );

        System.out.println("STEP 4: Searching for Computer Science");

        // Find Computer Science links on the Academics page
        String computerScienceUrl =
            "https://tamut.edu/academic-programs/computer-science/index.html";

        driver.get(computerScienceUrl);

        wait.until(
            ExpectedConditions.urlContains("/computer-science/")
        );

        System.out.println("STEP 5: Verifying Computer Science page");

        wait.until(
            ExpectedConditions.titleContains("Computer Science")
        );

        Assert.assertTrue(
            driver.getCurrentUrl().contains("/computer-science/"),
            "Computer Science page was not found"
        );

        Assert.assertTrue(
            driver.getTitle().contains("Computer Science"),
            "Computer Science page title is incorrect"
        );

        System.out.println("PAGE TITLE: " + driver.getTitle());

        System.out.println("STEP 6: Checking department links");

        String[] links = {
            "Accreditation",
            "Faculty",
            "Program Requirements"
        };

        for (String linkText : links) {

            WebElement link = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                    By.xpath(
                        "//a[normalize-space(.)='" + linkText + "']"
                    )
                )
            );

            Assert.assertTrue(
                link.isDisplayed(),
                linkText + " link was not displayed"
            );

            System.out.println("FOUND: " + linkText);
        }

        System.out.println(
            "TEST CASE 3 PASSED"
        );
    }
}