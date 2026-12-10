package com.framework.tests;

import com.framework.base.BaseTest;
import com.framework.pages.LoginPage;
import com.framework.pages.SecureAreaPage;
import com.framework.utils.ConfigReader;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.testng.Assert;
import org.testng.annotations.Test;

@Epic("Web App")
@Feature("Login")
public class LoginTest extends BaseTest {

    @Test(priority = 1, description = "Valid credentials se login")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Sahi username/password se login hona chahiye")
    public void validLoginTest() {
        SecureAreaPage secure = new LoginPage(driver)
                .loginAs(ConfigReader.get("username"), ConfigReader.get("password"));

        Assert.assertTrue(secure.getFlashMessage().contains("You logged into a secure area!"));
        Assert.assertTrue(secure.isLogoutVisible(), "Logout button nahi dikha");
    }

    @Test(priority = 2, description = "Galat password se login")
    @Severity(SeverityLevel.NORMAL)
    public void invalidPasswordTest() {
        LoginPage login = new LoginPage(driver);
        login.loginAs(ConfigReader.get("username"), "wrongPassword");

        Assert.assertTrue(login.getFlashMessage().contains("Your password is invalid!"));
    }

    @Test(priority = 3, description = "Galat username se login")
    @Severity(SeverityLevel.NORMAL)
    public void invalidUsernameTest() {
        LoginPage login = new LoginPage(driver);
        login.loginAs("wrongUser", "anything");

        Assert.assertTrue(login.getFlashMessage().contains("Your username is invalid!"));
    }

    @Test(priority = 4, description = "Login ke baad logout")
    @Severity(SeverityLevel.MINOR)
    public void logoutTest() {
        LoginPage login = new LoginPage(driver)
                .loginAs(ConfigReader.get("username"), ConfigReader.get("password"))
                .logout();

        Assert.assertTrue(login.getFlashMessage().contains("You logged out of the secure area!"));
    }
    @Test(priority = 6, description = "Username case-sensitive hona chahiye")
    @Severity(SeverityLevel.NORMAL)
    @Description("Sahi password ke saath 'TomSmith' (capital letters) se login nahi hona chahiye")
    public void caseSensitiveUsernameTest() {
        LoginPage login = new LoginPage(driver);
        login.loginAs("TomSmith", ConfigReader.get("password"));

        Assert.assertTrue(login.getFlashMessage().contains("Your username is invalid!"),
                "Capital letters wale username se login ho gaya - case-sensitivity check fail");
    }
    @Test(priority = 7, description = "Login page sahi se khulna chahiye")
    @Severity(SeverityLevel.BLOCKER)
    @Description("Login page ka title 'The Internet' hona chahiye")
    public void loginPageTitleTest() {
        LoginPage login = new LoginPage(driver);

        Assert.assertEquals(login.getTitle(), "The Internet",
                "Login page ka title galat hai - page sahi se nahi khula");
    }
}
