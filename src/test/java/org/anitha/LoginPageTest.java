package org.anitha;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;


public class LoginPageTest extends BaseTest{

    @Test
    public void loginPage() {
        driver.findElement(By.linkText("Form Authentication")).click();
        String URL_Name = driver.getCurrentUrl();
        String title = driver.getTitle();
        Assert.assertEquals(title, "The Internet", "Title Mismatch");
        String pageHeader = driver.findElement(By.xpath("//h2[contains(text(),'Login Page')]")).getText();
        Assert.assertEquals(pageHeader, "Login Page", "Heading Mismatch");
        System.out.println("URL of the page:" + URL_Name);
        System.out.println("Page title: " + title);
        System.out.println("Header: " + pageHeader);
        driver.findElement(By.xpath("//input[contains(@id,'user')]")).sendKeys("tomsmith");
        driver.findElement(By.id("password")).sendKeys("SuperSecretPassword!");
        driver.findElement(By.xpath("//button[@class='radius' and @type='submit']")).click();
    }
}
