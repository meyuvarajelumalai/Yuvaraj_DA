package com.pageobjectmodel;

import com.base.Base_Class;
import com.interfaceelements.ProfileUpdateInterfaceElements;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProfileUpdatePage extends Base_Class implements ProfileUpdateInterfaceElements {

    @FindBy(xpath = profileEdit_xpath)
    private static WebElement profileEdite;


    public ProfileUpdatePage() {
        PageFactory.initElements(driver, this);
    }

    public void profileUpdate() {
        clickOnElement(profileEdite);
    }
}
