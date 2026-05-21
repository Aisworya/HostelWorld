package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import utils.ConfigReader;

public class LoginTest extends BaseTest {

    @Test
    public void validLoginTest() {
        LoginPage login = new LoginPage(driver);
        login.login(
            ConfigReader.get("username"),
            ConfigReader.get("password")
        );
        Assert.assertTrue(driver.getTitle().contains("Dashboard"));
    }

    @Test
    public void invalidLoginTest() {
        LoginPage login = new LoginPage(driver);
        login.login("wrongUser", "wrongPass");
        Assert.assertTrue(login.isErrorDisplayed());
    }
}
