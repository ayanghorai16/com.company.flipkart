package com.company.flipkartDemo.pageFiles;

import com.company.flipkartDemo.utilities.BaseClass;
import com.company.flipkartDemo.utilities.ConfigurationFile;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Map;

public class LoginPage extends BaseClass {

    WebDriver driver;
    WebDriverWait wait;

    @FindBy(xpath = "//img[@title='Flipkart']")
    WebElement icon;

    @FindBy(xpath = "//span[contains(text(),'Login')]")
    WebElement loginButton;

    @FindBy(xpath = "//span[contains(text(),'Login')]")
    WebElement loginHeading;

    @FindBy(xpath = "(//input[@type='text'])[2]")
    WebElement emailInputBox;

    @FindBy(xpath = "//button[contains(text(),'Request OTP')]")
    WebElement requestOTPButton;

    @FindBy(xpath = "//span[contains(text(),'enter valid Email')]")
    WebElement invalidEmailErrorTextXpath;

    //In this way all required xpath should be written here

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public  void explicitWait(WebElement element, int time) {
        wait = new WebDriverWait(driver, Duration.ofSeconds(time));
        wait.until(ExpectedConditions.visibilityOf(element));
    }

    public boolean validateLandingOnHomePage(Map<String, Object> dataMap) {
        String landingUrl = driver.getCurrentUrl();

        if (landingUrl.equalsIgnoreCase(ConfigurationFile.loadProperties("url"))){
            return true;
        }

        return false;
    }

    public boolean validateFlipkartIcon () {
        explicitWait(icon, 30);
        String landingIconTitleText = icon.getAttribute("title");

        if (landingIconTitleText.equalsIgnoreCase("Flipkart")) {
            return true;
        }
        return false;
    }

    public boolean validateLoginButton (String button) {
        String loginButtonText = loginButton.getText();

        if (loginButtonText.contains(button)) {
            loginButton.click();
            return true;
        }
        return false;
    }

    public boolean validateLoginHeading (String text) {
        String loginHeadingText = loginHeading.getText();

        if (loginHeadingText.equalsIgnoreCase(text)) {
            return true;
        }
        return false;
    }

    public boolean enterUserEmail (Map<String, Object> dataMap) {
        emailInputBox.sendKeys(dataMap.get("Username").toString());
        String userNameText = emailInputBox.getAttribute("Value");

        if (userNameText.equalsIgnoreCase(dataMap.get("Username").toString())) {
            return true;
        }
        return false;
    }

    public boolean validateRequestOTPButton (String button) {
        String requestOTPButtonText = requestOTPButton.getText();

        if (requestOTPButtonText.contains(button)) {
            requestOTPButton.click();
            return true;
        }
        return false;
    }

    public boolean validateErrorForInvalidEmail (Map<String, Object> dataMap) {
        requestOTPButton.click();

        explicitWait(invalidEmailErrorTextXpath, 30);
        String invalidEmailErrorText = invalidEmailErrorTextXpath.getText();

        if (invalidEmailErrorText.equalsIgnoreCase(dataMap.get("ErrorMessage").toString())) {
            return true;
        }
        return false;
    }

}
