package tests;

import base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;

public class SearchHotelTest extends BaseTest {

    @Test
    public void searchHotelFlow() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        // ---------------- LOGIN ----------------

        driver.findElement(By.id("loginId")).sendKeys("your_username");
        driver.findElement(By.id("password")).sendKeys("your_password");
        driver.findElement(By.id("loginBtn")).click();

        // Wait until search box appears (means login success)
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("searchBox")));

        // ---------------- SEARCH HOTEL / CITY ----------------

        WebElement searchBox = driver.findElement(By.id("searchBox"));
        searchBox.sendKeys("Del"); // typing first 3 letters

        // Wait for auto-suggestion
        List<WebElement> suggestions =
                wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(
                        By.xpath("//ul[@class='suggestion-list']//li")));

        // Select first suggestion
        suggestions.get(0).click();

        // ---------------- SELECT CHECK-IN DATE ----------------

        driver.findElement(By.id("checkIn")).click();
        driver.findElement(By.xpath("//td[@data-date='2025-01-10']")).click();

        // ---------------- SELECT CHECK-OUT DATE ----------------

        driver.findElement(By.xpath("//td[@data-date='2025-01-12']")).click();

        // ---------------- SELECT ADULTS ----------------

        driver.findElement(By.id("adultPlus")).click(); // +1 adult

        // ---------------- SELECT CHILD (OPTIONAL) ----------------

        driver.findElement(By.id("childPlus")).click(); // +1 child

        // ---------------- SELECT ROOMS ----------------

        driver.findElement(By.id("roomPlus")).click(); // +1 room

        // ---------------- SELECT DIVISION ----------------

        driver.findElement(By.id("divisionDropdown")).click();
        driver.findElement(By.xpath("//li[text()='Domestic']")).click();

        // ---------------- SELECT AGENCY ----------------

        driver.findElement(By.id("agencyDropdown")).click();
        driver.findElement(By.xpath("//li[text()='ABC Travels']")).click();

        // ---------------- SELECT AGENT ----------------
        // Appears after agency selection

        wait.until(ExpectedConditions.elementToBeClickable(By.id("agentDropdown")));
        driver.findElement(By.id("agentDropdown")).click();
        driver.findElement(By.xpath("//li[text()='Rahul Sharma']")).click();

        // ---------------- CLICK SEARCH ----------------

        driver.findElement(By.id("searchBtn")).click();

        System.out.println("Search hotel test completed successfully");
    }
}
