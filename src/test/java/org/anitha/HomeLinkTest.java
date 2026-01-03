package org.anitha;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.tracing.opentelemetry.SeleniumSpanExporter;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;

public class HomeLinkTest extends BaseTest {

    @Test
    public void dynamicElements(){
        driver.findElement(By.linkText("Disappearing Elements")).click();
        String title=driver.getTitle();
        System.out.println("Page Title: "+title);
        Assert.assertEquals(title,"The Internet","Title mismatch");
        String header=driver.findElement(By.tagName("h3")).getText();
        System.out.println("Page Header: "+header);
        List<WebElement> homeLink=driver.findElements(By.xpath("//a[text()='Home')]"));
        if(!homeLink.isEmpty())
        {
            homeLink.get(0).click();

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
            WebElement h1 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("h1")));
            String homePage=h1.getText();
            if(homePage.equalsIgnoreCase("Not Found")) {
                System.out.println("Home Page: " + homePage);
                Assert.assertEquals(homePage, "Not Found", "Heading mismatch");
            }
            else if(homePage.equalsIgnoreCase("Welcome to the-internet")) {
                System.out.println("Home Page: " + homePage);
                Assert.assertEquals(homePage, "Welcome to the-internet", "Heading mismatch");
            }
            else {
                Assert.fail("Unexpected page: " + homePage);
            }
        }
        else
            {
                System.out.println("Home Button not present");
            }





    }
}
