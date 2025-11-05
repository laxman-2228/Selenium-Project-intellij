package com.demo.practic;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SliderDemo {


    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://testautomationpractice.blogspot.com/"); // Replace with your target URL
        driver.manage().window().maximize();
        WebElement scrollContainer = driver.findElement(By.xpath("//*[@id=\"slider-range\"]//span[1]")); // Use appropriate locator
        Thread.sleep(4000);
        // Scroll right by 300 pixels
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollLeft += 300;", scrollContainer);

        // Pause to observe
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
        }

        // Scroll left by 300 pixels
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollLeft -= 300;", scrollContainer);

        // Close browser
//		driver.quit();
    }

    }
