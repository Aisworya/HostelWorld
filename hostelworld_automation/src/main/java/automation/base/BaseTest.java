package automation.base;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class BaseTest {

    public static void main(String[] args) {

        // Step 1: Setup ChromeDriver
        WebDriverManager.chromedriver().setup();

        // Step 2: Create WebDriver object
        WebDriver driver = new ChromeDriver();

        // Step 3: Open website
        driver.get("https://hostelworld-dev.travel.zentrumhub.com/");

        // Step 4: Print page title
        System.out.println(driver.getTitle());

        // Step 5: Close browser
        driver.quit();
    }
}
