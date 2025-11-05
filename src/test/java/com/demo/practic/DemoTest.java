package com.demo.practic;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

public class DemoTest{
    WebDriver driver;
    long startTime;
    long endTime;

    @BeforeSuite
    public void launchBrowser(){
        startTime = System.currentTimeMillis();
        driver = new ChromeDriver();

    }

    @Test
    public void openOrangeHrm(){
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        System.out.println("OrangeHRM Opened");
    }

    @Test
    public void openSwagLabGreen(){
        driver.get("https://www.saucedemo.com/");
        System.out.println("Swag Lab Opened");
    }

    @Test
    public void openTestLeaf(){
        driver.get("https://www.leafground.com/dashboard.xhtml");
        System.out.println("Test leaf Opened");
    }

    @AfterSuite
    public void closeBrowser(){
        driver.quit();
        endTime = System.currentTimeMillis();
        long totalTime = startTime - endTime;
        System.out.println("Total Time Taken: "+totalTime);
    }



}
