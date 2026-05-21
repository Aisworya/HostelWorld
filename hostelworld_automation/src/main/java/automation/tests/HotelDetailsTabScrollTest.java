package automation.tests;

import java.util.LinkedHashMap;
import java.util.Map;

import automation.pages.HotelDetailsPage;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HotelDetailsTabScrollTest {

    // Replace this with the exact hotel details page URL you want to test.
    private static final String HOTEL_DETAILS_URL = "https://hostelworld-dev.travel.zentrumhub.com/";

    public static void main(String[] args) {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();

        try {
            driver.manage().window().maximize();
            driver.get(HOTEL_DETAILS_URL);

            HotelDetailsPage hotelDetailsPage = new HotelDetailsPage(driver);
            hotelDetailsPage.waitForAvailabilityPanel();

            // Tab heading -> expected section heading text
            Map<String, String> tabToSectionMap = new LinkedHashMap<>();
            tabToSectionMap.put("About", "About");
            tabToSectionMap.put("Facilities", "Facilities");
            tabToSectionMap.put("Reviews", "Reviews");
            tabToSectionMap.put("Map", "Map");

            int tolerancePx = 180;

            for (Map.Entry<String, String> entry : tabToSectionMap.entrySet()) {
                String tab = entry.getKey();
                String section = entry.getValue();

                hotelDetailsPage.clickTab(tab);
                hotelDetailsPage.waitForScrollToSettle();
                hotelDetailsPage.waitForSectionHeading(section);

                boolean scrolledCorrectly = hotelDetailsPage.isSectionNearTop(section, tolerancePx);
                if (!scrolledCorrectly) {
                    throw new AssertionError(
                            "Scroll verification failed for tab '" + tab + "'. Section '" + section
                                    + "' was not near the top of viewport.");
                }
                System.out.println("PASS: " + tab + " tab scrolls to " + section + " section.");
            }

            System.out.println("All tab-heading scroll checks passed.");
        } finally {
            driver.quit();
        }
    }
}
