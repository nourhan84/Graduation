package tests;

import base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CoursesTest extends BaseTest {

    @Test
    public void openCourseDetails() {

        wait.until(ExpectedConditions.elementToBeClickable(
                By.linkText("جميع الدورات")
        )).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector(".course-card")
        )).click();

        Assert.assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//h3[contains(text(),'حول الدورة')]")
                )).isDisplayed()
        );
    }
}




