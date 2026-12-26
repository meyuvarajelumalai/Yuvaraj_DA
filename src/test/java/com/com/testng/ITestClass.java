package com.com.testng;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class ITestClass {
    WebDriver driver;

    @BeforeMethod
    public void beforeMethod() {
//        driver = new ChromeDriver();
//        driver.manage().window().maximize();
//        driver.get("https://www.google.com/?zx=1779373598047");

    }
@AfterMethod
    public void afterMethod() {
        driver.quit();


    }
    @Test(retryAnalyzer = ReTest.class)
    public void testMethod(){
//        String title = driver.getTitle();
//        Assert.assertEquals(title,"google");
        int i = 10;
        System.out.println(i/0);
        System.out.println("Test Fail");
    }
    }