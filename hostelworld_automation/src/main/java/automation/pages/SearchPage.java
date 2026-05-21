package automation.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SearchPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    public SearchPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    // Search wrapper (specific div requested)
    private final By searchWrapper = By.cssSelector("travel-ui-search-hotels div.search-wrapper.true");

    // City search
    private final By searchBox = By.xpath("//input[contains(@placeholder,'city')]");
    private final By firstSuggestion = By.xpath("(//li)[1]");

    // Calendar
    private final By calendarField = By.xpath("//div[contains(@class,'date')]");
    private final By checkInDate = By.xpath("(//td[not(contains(@class,'disabled'))])[1]");
    private final By checkOutDate = By.xpath("(//td[not(contains(@class,'disabled'))])[2]");

    // Guest / Adult section
    private final By guestField = By.xpath("//div[contains(text(),'Guests')]");
    private final By addAdultButton = By.xpath("(//button[contains(text(),'+')])[1]");

    // Search
    private final By searchButton = By.xpath("//button[contains(text(),'Search')]");

    public WebElement getSearchWrapper() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(searchWrapper));
    }

    public void clickSearchWrapper() {
        wait.until(ExpectedConditions.elementToBeClickable(searchWrapper)).click();
    }

    // Actions
    public void enterCity(String city) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(searchBox)).sendKeys(city);
    }

    public void selectFirstSuggestion() {
        wait.until(ExpectedConditions.elementToBeClickable(firstSuggestion)).click();
    }

    public void openCalendar() {
        wait.until(ExpectedConditions.elementToBeClickable(calendarField)).click();
    }

    public void selectDates() {
        wait.until(ExpectedConditions.elementToBeClickable(checkInDate)).click();
        wait.until(ExpectedConditions.elementToBeClickable(checkOutDate)).click();
    }

    // Open guest section
    public void openGuestSelection() {
        wait.until(ExpectedConditions.elementToBeClickable(guestField)).click();
    }

    // Increase adult count
    public void increaseAdultCount() {
        wait.until(ExpectedConditions.elementToBeClickable(addAdultButton)).click();
    }

    public void clickSearch() {
        wait.until(ExpectedConditions.elementToBeClickable(searchButton)).click();
    }
}
