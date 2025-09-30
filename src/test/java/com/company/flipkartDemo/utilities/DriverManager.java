package com.company.flipkartDemo.utilities;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.util.HashMap;
import java.util.Map;

public class DriverManager {

    public static WebDriver driver;
    public static DriverManager instance = null;


    public static DriverManager getInstance() {
        if (instance == null) {
            instance = new DriverManager();
        }
        return instance;
    }

    public void setUpDriver() {
        String browserNameProp =ConfigurationFile.loadProperties("browser");
        String testEnvironmentUrl = ConfigurationFile.loadProperties("url");

        if (browserNameProp.equalsIgnoreCase("chrome")) {
            System.setProperty("webdriver.chrome.driver", "ChromeDriver/chromedriver.exe");
            ChromeOptions chromeOptions = new ChromeOptions();
            chromeOptions.addArguments("--remote-allow-origins=*");
            chromeOptions.setAcceptInsecureCerts(true);
            chromeOptions.addArguments("--allow-running-insecure-content");
            Map<String, Object> prefs = new HashMap<String, Object>();
            prefs.put("profile.default_content_setting_values.notifications", 1);
            chromeOptions.setExperimentalOption("prefs", prefs);
            driver = new ChromeDriver(chromeOptions);

        } else if (browserNameProp.equalsIgnoreCase("edge")) {


        }
        System.out.println(testEnvironmentUrl);
        driver.get(testEnvironmentUrl);
        //log.info("--chrome browser initialized--");
        BaseClass.maximizewindow(driver);
        BaseClass.pageLoadTimeOut(driver);
        BaseClass.clearCookie(driver);
    }

}
