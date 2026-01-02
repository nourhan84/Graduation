package tests;

import base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.ArrayList;

public class FooterLinksTest extends BaseTest {

    @Test
    public void verifyFacebookLink() {

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("footer a[href*='facebook']")
        )).click();

        Assert.assertTrue(driver.getCurrentUrl().contains("facebook.com"));
    }

    @Test
    public void verifyLinkedInLink() {

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("footer a[href*='linkedin']")
        )).click();

        Assert.assertTrue(driver.getCurrentUrl().contains("linkedin.com"));
    }

    @Test
    public void verifyInstagramLink() {

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("footer a[href*='instagram']")
        )).click();

        // Instagram غالبًا بيفتح في Tab جديد
        ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
        driver.switchTo().window(tabs.get(1));

        Assert.assertTrue(driver.getCurrentUrl().contains("instagram.com"));
    }
}



