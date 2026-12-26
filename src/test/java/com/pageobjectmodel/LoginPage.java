package com.pageobjectmodel;

import com.base.Base_Class;
import com.interfaceelements.LoginPageInterfaceElements;
import com.pageobjectmanager.PageObjectManager;
import com.utility.ExcelUtility;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.io.IOException;

public class LoginPage extends Base_Class implements LoginPageInterfaceElements {

    @FindBy(id = username_id)
    private static WebElement username;

    @FindBy(css = password_css)
    private static WebElement password;


    @FindBy(xpath = loginButton_xpath)
    private static WebElement loginButton;

    @FindBy(xpath = title_xpath)
    private static WebElement title;


    public LoginPage() {
        PageFactory.initElements(driver, this);
    }

    public static void validLogin() throws InterruptedException, IOException {
        Thread.sleep(5000);
        passInput(username, PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("username"));
        passInput(password, PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("password"));
        clickOnElement(loginButton);
        Thread.sleep(5000);
        validation(title, ExcelUtility.getCellValue("DATA","ID","Title"));


    }
}
