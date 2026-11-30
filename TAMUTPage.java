package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class TAMUTPage {

    private WebDriver driver;
    private WebDriverWait wait;

    public TAMUTPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(
            driver, Duration.ofSeconds(15)
        );
    }

    // Click a link containing the specified text
    public void clickLink(String text) {
        By locator = By.xpath(
            "//a[contains(normalize-space(.),'" + text + "')]"
        );

        wait.until(
            ExpectedConditions.elementToBeClickable(locator)
        ).click();
    }

    // Check whether a link is visible
    public boolean isLinkDisplayed(String text) {
        By locator = By.xpath(
            "//a[contains(normalize-space(.),'" + text + "')]"
        );

        try {
            return wait.until(
                ExpectedConditions.visibilityOfElementLocated(locator)
            ).isDisplayed();

        } catch (org.openqa.selenium.TimeoutException e) {
            return false;
        }
    }

    // Check whether the page title contains specified text
    public boolean titleContains(String text) {
        return wait.until(
            ExpectedConditions.titleContains(text)
        );
    }

    // Hover over a navigation menu
    public void hoverMenu(String menu) {
        By locator = By.xpath(
            "//*[self::a or self::button]" +
            "[normalize-space(.)='" + menu + "']"
        );

        WebElement element = wait.until(
            ExpectedConditions.visibilityOfElementLocated(locator)
        );

        new Actions(driver)
            .moveToElement(element)
            .perform();
    }

    // Search the TAMUT website
    public void search(String keyword) {
        By searchBox = By.cssSelector(
            "input[type='search'], input[name='q']"
        );

        WebElement search = wait.until(
            ExpectedConditions.visibilityOfElementLocated(searchBox)
        );

        search.clear();
        search.sendKeys(keyword);
        search.sendKeys(Keys.ENTER);

        wait.until(
            ExpectedConditions.or(
                ExpectedConditions.urlContains("search"),
                ExpectedConditions.titleContains(keyword)
            )
        );
    }

    // Click the first Computer Science search result
    public void clickFirstComputerScienceResult() {
        By locator = By.xpath(
            "(//a[contains(translate(normalize-space(.),"
            + "'ABCDEFGHIJKLMNOPQRSTUVWXYZ',"
            + "'abcdefghijklmnopqrstuvwxyz'),"
            + "'computer science')])[1]"
        );

        wait.until(
            ExpectedConditions.elementToBeClickable(locator)
        ).click();
    }

    // Click the first Women search result
    public void clickFirstWomenResult() {
        By locator = By.xpath(
            "(//a[contains(translate(normalize-space(.),"
            + "'ABCDEFGHIJKLMNOPQRSTUVWXYZ',"
            + "'abcdefghijklmnopqrstuvwxyz'),"
            + "'women')])[1]"
        );

        wait.until(
            ExpectedConditions.elementToBeClickable(locator)
        ).click();
    }
}