import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import java.time.Duration;

public class SeleniumCheckout {
    public static void main(String[] args) {
        // Setup ChromeDriver (WebDriverManager is built into modern Selenium 4)
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();

        try {
            driver.get("https://hostelworld-dev.travel.zentrumhub.com/checkout/...");

            // --- Guest Details ---
            WebElement firstName = driver.findElement(By.xpath("//input[contains(@placeholder, 'First Name')]"));
            firstName.sendKeys("Jane");

            WebElement lastName = driver.findElement(By.xpath("//input[contains(@placeholder, 'Last Name')]"));
            lastName.sendKeys("Doe");

            // --- Contact Info ---
            WebElement email = driver.findElement(By.xpath("//input[contains(@placeholder, 'Email')]"));
            email.sendKeys("janedoe@example.com");

            WebElement phone = driver.findElement(By.xpath("//input[contains(@placeholder, 'Phone')]"));
            phone.sendKeys("1234567890");

            // --- Billing Address ---
            WebElement address1 = driver.findElement(By.xpath("//input[contains(@placeholder, 'Address Line 1')]"));
            address1.sendKeys("123 Main St");

            WebElement city = driver.findElement(By.xpath("//input[contains(@placeholder, 'City')]"));
            city.sendKeys("New York City");

            // --- Click Submit ---
            WebElement submitBtn = driver.findElement(By.xpath("//button[contains(text(), 'Continue to Pay')]"));
            submitBtn.click();

            // Wait to observe results
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        } finally {
            driver.quit();
        }
    }
}