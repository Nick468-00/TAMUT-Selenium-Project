package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import base.BaseTest;

public class TestCase5 extends BaseTest {

    @Test
    public void verifyWomenThroughAlumniNavigation() {

        WebDriverWait wait = new WebDriverWait(
            driver, Duration.ofSeconds(20)
        );

        System.out.println("STEP 1: Opening Texas A&M Texarkana");

        driver.get("https://tamut.edu/index.html");

        wait.until(
            ExpectedConditions.titleContains("Texas A&M")
        );

        System.out.println("STEP 2: Opening Alumni page");

        driver.get("https://tamut.edu/alumni/index.html");

        wait.until(
            ExpectedConditions.urlContains("/alumni/")
        );

        System.out.println("CURRENT URL: " + driver.getCurrentUrl());
        System.out.println("PAGE TITLE: " + driver.getTitle());

        System.out.println("STEP 3: Checking Alumni page");

        Assert.assertTrue(
            driver.getCurrentUrl().contains("/alumni/"),
            "Alumni page did not open"
        );

        System.out.println("STEP 4: Printing available links");

        driver.findElements(By.tagName("a")).forEach(link -> {
            System.out.println(
                "TEXT: [" + link.getText() +
                "] | URL: " + link.getAttribute("href")
            );
        });

        System.out.println("STEP 5: Checking Order Alumni Brick");

        By brickLocator = By.xpath(
            "//a[contains(translate(normalize-space(.), " +
            "'ABCDEFGHIJKLMNOPQRSTUVWXYZ'," +
            "'abcdefghijklmnopqrstuvwxyz'), 'brick')]"
        );

        boolean brickFound = driver.findElements(brickLocator)
            .stream()
            .anyMatch(WebElement::isDisplayed);

        Assert.assertTrue(
            brickFound,
            "No visible brick-related link was found on Alumni page"
        );

        System.out.println("Brick-related link found!");

        System.out.println("TEST CASE 5 DIAGNOSTIC COMPLETED");
    }
}