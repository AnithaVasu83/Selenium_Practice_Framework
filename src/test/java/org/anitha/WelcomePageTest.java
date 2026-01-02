package org.anitha;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;


public class WelcomePageTest extends BaseTest{


    @Test
    public void welcomePage(){
        //JavascriptExecutor js=(JavascriptExecutor)driver;
        //js.executeScript("window.scrollTo(0,document.body.scrollHeight)");
        //js.executeScript("window.scrollTo(0,0)");
        String URL_Name=driver.getCurrentUrl();
        String title=driver.getTitle();
        Assert.assertEquals(title,"The Internet","Title Mismatch");
        String pageHeader=driver.findElement(By.xpath("//h1[@class='heading']")).getText();
        Assert.assertEquals(pageHeader,"Welcome to the-internet","Heading Mismatch");
        driver.findElement(By.linkText("Form Authentication")).click();
        System.out.println("URL of the page:" +URL_Name);
        System.out.println("Page title: "+title);
        System.out.println("Header: "+ pageHeader);




    }
}
