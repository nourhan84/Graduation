package tests;

import base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AuthTest extends BaseTest {

    @Test
    public void loginWithInvalidCredentials() {

        wait.until(ExpectedConditions.elementToBeClickable(
                By.linkText("تسجيل الدخول")
        )).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.name("username")
        )).sendKeys("wrong");

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.name("password")
        )).sendKeys("wrong");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("button[type='submit']")
        )).click();

        Assert.assertTrue(driver.getPageSource().contains("خطأ"));
    }
}
