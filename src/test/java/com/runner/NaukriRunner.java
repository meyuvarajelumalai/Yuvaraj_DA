package com.runner;

import com.base.Base_Class;
import com.listener.ExtentReport_Test;
import com.listener.ITestListenerClass;
import com.pageobjectmanager.PageObjectManager;
import org.testng.annotations.*;

import java.io.IOException;


@Listeners(ITestListenerClass.class)
public class NaukriRunner extends Base_Class {

    @BeforeClass
    public void setupProperty() {
        launchBrowser(PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("browser"));
        launchUrl(PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("url"));
    }

    @Test
    public void naukriValidLogin() throws IOException, InterruptedException {
        ExtentReport_Test.extenttest = extentReports.createTest("Login test" + " : " + Thread.currentThread().getStackTrace()[1].getMethodName()
                        .toString()).info("Naukri Web Application Testing");

        PageObjectManager.getPageObjectManager().getLoginPage().validLogin();
    }

    @Test
    public void validProfileUpdate() {
        PageObjectManager.getPageObjectManager().getProfileUpdatePage().profileUpdate();
    }

    @AfterClass
    public void tearDown() {
        browserTermination();
    }

    @BeforeSuite
    public void reportStart() {
    extentReportStart(PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("start"));
    }

    @AfterSuite
    public void reportEnd() throws IOException {
        extentReportTearDown(PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("end"));

    }
}
