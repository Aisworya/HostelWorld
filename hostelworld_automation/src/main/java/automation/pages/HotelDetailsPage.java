package automation.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HotelDetailsPage {

    private final WebDriver driver;
    private final WebDriverWait wait;
    private final JavascriptExecutor js;

    private final By availabilityPanel = By.cssSelector("div.availability-div");

    public HotelDetailsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        this.js = (JavascriptExecutor) driver;
    }

    public void waitForAvailabilityPanel() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(availabilityPanel));
    }

    public void clickTab(String tabName) {
        By tabLocator = By.xpath(
                "//div[contains(@class,'availability-div')]//*[self::a or self::button or self::span or self::li][normalize-space()='"
                        + tabName + "']");
        wait.until(ExpectedConditions.elementToBeClickable(tabLocator)).click();
    }

    public void waitForSectionHeading(String sectionHeading) {
        By sectionLocator = By.xpath("//*[self::h1 or self::h2 or self::h3 or self::h4 or self::h5 or self::h6][contains(normalize-space(),'"
                + sectionHeading + "')]");
        wait.until(ExpectedConditions.visibilityOfElementLocated(sectionLocator));
    }

    public boolean isSectionNearTop(String sectionHeading, int tolerancePx) {
        By sectionLocator = By.xpath("//*[self::h1 or self::h2 or self::h3 or self::h4 or self::h5 or self::h6][contains(normalize-space(),'"
                + sectionHeading + "')]");

        try {
            WebElement heading = wait.until(ExpectedConditions.visibilityOfElementLocated(sectionLocator));
            Number top = (Number) js.executeScript(
                    "return arguments[0].getBoundingClientRect().top;",
                    heading);
            return top.doubleValue() >= 0 && top.doubleValue() <= tolerancePx;
        } catch (TimeoutException ex) {
            return false;
        }
    }

    public void waitForScrollToSettle() {
        wait.until(d -> {
            Number y1 = (Number) js.executeScript("return window.pageYOffset;");
            try {
                Thread.sleep(250);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            Number y2 = (Number) js.executeScript("return window.pageYOffset;");
            return Math.abs(y2.doubleValue() - y1.doubleValue()) < 2;
        });
    }
}
