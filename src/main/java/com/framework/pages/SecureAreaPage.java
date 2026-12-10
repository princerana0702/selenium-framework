package com.framework.pages;

import com.framework.base.BasePage;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/** Login ke baad wala page. */
public class SecureAreaPage extends BasePage {

    private final By heading      = By.tagName("h2");
    private final By flashMessage = By.id("flash");
    private final By logoutButton = By.cssSelector("a[href='/logout']");

    public SecureAreaPage(WebDriver driver) {
        super(driver);
    }

    @Step("Secure area heading check kiya")
    public String getHeading() {
        return getText(heading);
    }

    @Step("Success message padha")
    public String getFlashMessage() {
        return getText(flashMessage);
    }

    @Step("Logout button dikh raha hai?")
    public boolean isLogoutVisible() {
        return isDisplayed(logoutButton);
    }

    @Step("Logout kiya")
    public LoginPage logout() {
        click(logoutButton);
        return new LoginPage(driver);
    }
}
