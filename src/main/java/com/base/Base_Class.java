package com.base;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import org.junit.Assert;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.Select;

import java.awt.*;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public abstract class Base_Class {

    public  static WebDriver driver;

    public static ExtentReports extentReports;

    public static File file;

    protected static WebDriver launchBrowser(String browserName) {
    try {
        if (browserName.equalsIgnoreCase("chrome")){
            driver = new ChromeDriver();
        } else if (browserName.equalsIgnoreCase("firefox")) {
            driver = new FirefoxDriver();
        } else if (browserName.equalsIgnoreCase("edge")) {
            driver = new EdgeDriver();
        }
    } catch (Exception e) {
        Assert.fail("ERROR : OCCURE DURING BROWSER LAUNCH");
    }
    driver.manage().window().maximize();
    return driver;
    }

protected static void launchUrl(String url) {
    try {
        driver.get(url);
    } catch (Exception e) {
        Assert.fail("ERROR : OCCURE DURING URL LAUNCH");
    }
    }
protected static void passInput(WebElement element, String value){
    try {
element.sendKeys(value);
    } catch (Exception e) {
        Assert.fail("ERROR : OCCURE VALUE PASSING");
    }
    }
protected static void clickOnElement(WebElement element){
    try {
element.click();
    } catch (Exception e) {
        Assert.fail("ERROR : OCCURE ELEMENT CLICK");
    }
    }
protected static void windowHandeling(int number){
    try {
        List<String> allWindow = new ArrayList<>(driver.getWindowHandles());
        driver.switchTo().window(allWindow.get(number));

    } catch (Exception e) {
        Assert.fail("ERROR : OCCURE DURING WINDOW HANDELING");
    }
    }
protected static void browserTermination(){
try {
driver.quit();
    } catch (Exception e) {
    Assert.fail("ERROR : OCCURE DURING BROWSER TERMINATION");
    }
    }

protected  static void selectOptions(WebElement element, String type, String value){
    try {
        Select select = new Select(element);
        boolean multiple = select.isMultiple();
        System.out.println(multiple);
        if (type.equalsIgnoreCase("TEXT")) {
            select.selectByVisibleText(value);
        } else if (type.equalsIgnoreCase("INDEX")) {
            select.selectByIndex(Integer.parseInt(value));
        } else if (type.equalsIgnoreCase("VALUE")) {
            select.selectByValue(value);
        }

    } catch (Exception e) {
        Assert.fail("ERROR : OCCURE DURING VALUE SELECTION");
    }
    }

    protected static void deSelectOptions(WebElement element, String type, String value){
        try {
            Select select = new Select(element);
            if (type.equalsIgnoreCase("TEXT")) {
                select.deselectByVisibleText(value);
            } else if (type.equalsIgnoreCase("INDEX")) {
                select.deselectByIndex(Integer.parseInt(value));
            } else if (type.equalsIgnoreCase("VALUE")) {
                select.deselectByValue(value);
            }
        } catch (Exception e) {
            Assert.fail("ERROR : OCCURE DURING VALUE DESELECTION");
        }
    }
protected static void getText(WebElement element){
    try {
        String text = element.getText();
        System.out.println(text);
    } catch (Exception e) {
        Assert.fail("ERROR : OCCURE DURING TEXT GETTING");
    }
    }

protected static void screenshort(String location){
    try {
        Date currentDate = new Date();
        System.out.println(currentDate);
        String dateFile = currentDate.toString().replace(" ", "_").replace(":", "_");
        System.out.println(dateFile);
        File screenshot = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
        FileHandler.copy(screenshot, new File(location + dateFile + ".png"));

    } catch (Exception e) {
        Assert.fail("ERROR : OCCURE DURING SCREENSHORT");
    }
    }
    protected static void validation(WebElement element, String expected){
    try {
        String actual = element.getText();
        System.out.println(actual);
    Assert.assertEquals(actual,expected);
    } catch (Exception e) {
        Assert.fail("ERROR : OCCURE DURING VALIDATION");
    }
    }
    public static void extentReportStart(String location) {
        extentReports = new ExtentReports();
        file = new File(location);
        ExtentSparkReporter sparkReporter = new ExtentSparkReporter(file);
        extentReports.attachReporter(sparkReporter);
        extentReports.setSystemInfo("OS", System.getProperty("os.name"));
        extentReports.setSystemInfo("Java Version", System.getProperty("java.version"));
    }
    public static void extentReportTearDown(String location) throws IOException {
        extentReports.flush();
        file = new File(location);
        Desktop.getDesktop().browse((file).toURI());
    }

    public String takeScreenshot() throws IOException {
        TakesScreenshot screenshot = (TakesScreenshot) driver;
        String timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        File scrfile = screenshot.getScreenshotAs(OutputType.FILE);
        File destfile = new File("Screenshort\\.png" + "_" + timeStamp + ".png");
        FileHandler.copy(scrfile, destfile);
        return destfile.getAbsolutePath();
    }
    }