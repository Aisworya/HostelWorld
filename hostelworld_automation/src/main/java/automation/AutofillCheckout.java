package automation;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import io.github.bonigarcia.wdm.WebDriverManager;

import java.time.Duration;

public class AutofillCheckout {

    public static void main(String[] args) {

        // Setup ChromeDriver automatically
        System.out.println("Program started...");


        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();
        driver.get("https://hostelworld-staging.travel.zentrumhub.com/checkout/728f73d1-32b1-42c5-ab1a-3d272852f065/pci-checkout");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        try {

            // Wait for first name field
            WebElement firstName = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.cssSelector("input[name='firstName']")
                    ));
            firstName.sendKeys("John");

            // Last Name
            driver.findElement(By.cssSelector("input[name='lastName']")).sendKeys("Doe");

            // Email
            driver.findElement(By.cssSelector("input[name='email']")).sendKeys("john.doe@example.com");

            // Phone
            driver.findElement(By.cssSelector("input[name='phone']")).sendKeys("9876543210");

            // Address
            driver.findElement(By.cssSelector("input[name='address']")).sendKeys("123 Main Street");

            // City
            driver.findElement(By.cssSelector("input[name='city']")).sendKeys("Pune");

            // ZIP
            driver.findElement(By.cssSelector("input[name='zip']")).sendKeys("411001");

            // ==============================
            // Handling PCI Card iFrame Fields
            // ==============================

            // Card Number iframe
            driver.switchTo().frame(driver.findElement(By.cssSelector("iframe[src*='cardnumber']")));
            driver.findElement(By.name("cardnumber")).sendKeys("4111111111111111");
            driver.switchTo().defaultContent();

            // Expiry iframe
            driver.switchTo().frame(driver.findElement(By.cssSelector("iframe[src*='exp-date']")));
            driver.findElement(By.name("exp-date")).sendKeys("122030");
            driver.switchTo().defaultContent();

            // CVV iframe
            driver.switchTo().frame(driver.findElement(By.cssSelector("iframe[src*='cvc']")));
            driver.findElement(By.name("cvc")).sendKeys("123");
            driver.switchTo().defaultContent();

            System.out.println("✅ Form filled successfully!");

            Thread.sleep(3000);

        } catch (Exception e) {
            System.out.println("❌ Error: " + e.getMessage());
        }

        // driver.quit(); // Uncomment if you want browser to close
    }
}
