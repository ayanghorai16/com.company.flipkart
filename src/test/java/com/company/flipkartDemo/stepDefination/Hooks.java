package com.company.flipkartDemo.stepDefination;

import com.company.flipkartDemo.utilities.DriverManager;
import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.apache.commons.io.FileUtils;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Hooks extends DriverManager {
    private static final Log log = LogFactory.getLog(Hooks.class);
    //private static Scenario scenario;

    /*private List<String> scenarioSteps = new ArrayList<>();
    private static boolean isInitialized = false;

    @Before
    public void beforeScenario(Scenario scenario) {
        scenarioSteps.clear();
        scenarioSteps.addAll(scenario.getSourceTagNames());
    }*/

    /*
    *//*@AfterStep
    public void AddScreenShot(Scenario scenario) throws IOException {

        File sourcePath = ((TakesScreenshot) DriverManager.driver).getScreenshotAs(OutputType.FILE);
        byte[] fileContent = FileUtils.readFileToByteArray(sourcePath);
        scenario.attach(fileContent, "image/png", "image");
        // Allure.addAttachment("Screenshot","image/png",new ByteArrayInputStream(fileContent), "png");
        if (scenario.isFailed()) {
            log.error("--Failed screenshot attached successfully--");
            Allure.addAttachment("Screenshot on Failure", "image/png", new ByteArrayInputStream(fileContent), "png");
        } else {
            log.info("--Screenshot attached successfully--");
            Allure.addAttachment("Screenshot with Passed results", "image/png", new ByteArrayInputStream(fileContent), "png");
        }
    }*/

//    @AfterStep
    public void captureAndAttachScreenshotForFailedStep(Scenario scenario) {
        if (scenario.isFailed()) {
            final byte[] screenShot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
            scenario.attach(screenShot, "image/png", "Screenshot");
        }

    }

//    @AfterStep(order = 1)
    public void captureAndAttachScreenshot(Scenario scenario){
        if (!scenario.isFailed()) {
            final byte[] screenShot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
            scenario.attach(screenShot, "image/png", "Screenshot");
        }

    }

    @After(order = 0)
    public void closeBrowser(Scenario scenario) {
        if(!scenario.isFailed()) {
            if (driver != null) {
                driver.quit();
                driver = null;
                log.info("--Browser closed successfully--");
            }
        }
    }

}
