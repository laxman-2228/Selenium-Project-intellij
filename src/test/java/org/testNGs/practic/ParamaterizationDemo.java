package org.testNGs.practic;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class ParamaterizationDemo {
    WebDriver d;

    @Parameters({"Url"})
    @Test(priority = 1)
    public void launchBrowser(String url){
        d = new ChromeDriver();
        d.get(url);
    }

    @Parameters({"userName","passWord"})
    @Test(priority = 2)
    public void loginOrm(String username , String password){
        d.findElement(By.xpath("//input[@name=\"username\"]")).sendKeys(username);
        d.findElement(By.xpath("//input[@name=\"password\"]")).sendKeys(password);
        d.findElement(By.xpath("//button[@type=\"submit\"]")).click();
    }

    @Test(priority = 3)
    public void logoutOrm(){
        d.findElement(By.xpath("//span[@class=\"oxd-userdropdown-tab\"]")).click();
        d.findElement(By.xpath("//a[text()='Logout']")).click();
    }
}
