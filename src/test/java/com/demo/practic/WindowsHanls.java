package com.demo.practic;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class WindowsHanls {
    static public Actions actions;

    public static void main(String[] args) throws InterruptedException {


        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().deleteAllCookies();


        driver.get("https://testautomationpractice.blogspot.com");
        String title1 = driver.getTitle();
        System.out.println(title1);

        WebElement searchbox = driver.findElement(By.xpath("//input[@class='wikipedia-search-input']"));

        actions = new Actions(driver);

        actions.sendKeys(searchbox, "selenium").perform();
        actions.sendKeys(searchbox, Keys.ENTER).perform();
        Thread.sleep(3000);

        List<WebElement> lists = driver.findElements(By.xpath("(//div[@class=\"wikipedia-search-results\"]//div/a)"));
        for (WebElement searchElement : lists) {
            String text = searchElement.getText();
            System.out.println(text);
            searchElement.click();
//            actions.sendKeys(searchElement).click().build().perform();
        }

        String parentwindow = driver.getWindowHandle();
        System.out.println(parentwindow);

        Set<String> childswindow = driver.getWindowHandles();
        List<String> list = new ArrayList<>(childswindow);

        driver.switchTo().window(list.get(1));
        String title2 = driver.getTitle();
        System.out.println(title2);

        for (String childlinks : childswindow) {
            driver.switchTo().window(childlinks);
            String titles = driver.getTitle();
            System.out.println(titles);
        }

        int count=0;
        for (String countlinks : childswindow) {
            if (parentwindow != countlinks) {
                driver.switchTo().window(countlinks);
                String counttitle = driver.getTitle();
                System.out.println("Counted Links: "+counttitle);
                count++;
            }
            System.out.println("Number Of Links: "+count);

        }


        Thread.sleep(3000);
        driver.quit();

    }
}
