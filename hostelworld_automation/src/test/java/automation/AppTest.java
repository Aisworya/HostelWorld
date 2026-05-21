package automation;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AppTest {

    public static void main(String[] args) {

        // Setup ChromeDriver
        WebDriverManager.chromedriver().setup();

        // Open Chrome browser
        WebDriver driver = new ChromeDriver();

        // Open website
        driver.get("https://hostelworld-dev.travel.zentrumhub.com/");

        // Print title
        System.out.println(driver.getTitle());

        // Close browser
        driver.quit();
    }
}

