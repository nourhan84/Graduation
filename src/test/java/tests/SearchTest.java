package tests;

import base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SearchTest extends BaseTest {

    @Test
    public void searchWithValidKeyword() {

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("input[type='search']")
        )).sendKeys("كيف تنضم إلى البنك");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("button[type='submit']")
        )).click();

        Assert.assertTrue(driver.getTitle().contains("كيف تنضم إلى البنك"));
    }
}



