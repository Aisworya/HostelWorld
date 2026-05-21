package automation.tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import automation.pages.SearchPage;

public class HostelworldTest {

    public static void main(String[] args) {

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();
        driver.get("https://hostelworld-dev.travel.zentrumhub.com/");

        SearchPage searchPage = new SearchPage(driver);

        // Focus the specific wrapper div before interacting with inputs
        searchPage.clickSearchWrapper();

        // Enter city
        searchPage.enterCity("Goa");

        searchPage.selectFirstSuggestion();

        // Select dates
        searchPage.openCalendar();
        searchPage.selectDates();

        // Increase adult count
        searchPage.openGuestSelection();
        searchPage.increaseAdultCount();

        // Click search
        searchPage.clickSearch();

        driver.quit();
    }
}
