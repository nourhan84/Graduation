package tests;

import base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;

public class EndToEndTest extends BaseTest {

    @Test
    public void endToEndScenario() {

        wait.until(ExpectedConditions.elementToBeClickable(
                By.linkText("تسجيل الدخول")
        )).click();

        // بيانات valid (حطي أي بيانات مطلوبة)
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.name("username")
        )).sendKeys("test");

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.name("password")
        )).sendKeys("test");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("button[type='submit']")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.linkText("جميع الدورات")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector(".course-card")
        )).click();

        Assert.assertTrue(driver.getPageSource().contains("الدورة"));
    }
}

