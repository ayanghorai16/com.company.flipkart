package com.company.flipkartDemo.stepDefination;

import com.company.flipkartDemo.pageFiles.LoginPage;
import com.company.flipkartDemo.utilities.BaseClass;
import com.company.flipkartDemo.utilities.DriverManager;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import static org.junit.Assert.assertTrue;

public class LoginStep extends BaseClass {
    DriverManager driverManager = DriverManager.getInstance();
    LoginPage loginPage = null;

    //Other required page step file should be initialised in same way if required

    public Map<String, Object> dataMap = new HashMap<String, Object>();

    public LoginStep() {
        dataReadFromConfig();
    }

    @Given("User navigate to the Flipkart website for testcase {string}")
    public void user_navigate_to_the_flipkart_website_for_testcase(String testCaseId) throws IOException {
        System.out.println("Execution started for testcase" + testCaseId);

        driverManager.setUpDriver();
        dataMap = readDataFromExcel(testCaseId, UItestSheet);
        loginPage = new LoginPage(driver);
        //Other step files driver also have to initialize here

        boolean result = loginPage.validateLandingOnHomePage(dataMap);
        assertTrue(result);
    }


    @Then("Validate Flipkart icon is available on the page")
    public void validate_flipkart_icon_is_available_on_the_page() throws Throwable {
        // Write code here that turns the phrase above into concrete actions
        boolean result = loginPage.validateFlipkartIcon();
        assertTrue(result);
    }


    @When("{string} button is getting displayed and user clicks on it")
    public void button_is_getting_displayed_and_user_clicks_on_it(String button) throws Throwable {
        // Write code here that turns the phrase above into concrete actions
        boolean result = loginPage.validateLoginButton(button);
        assertTrue(result);
    }


    @Then("{string} heading is getting displayed")
    public void heading_is_getting_displayed(String text) throws Throwable {
        // Write code here that turns the phrase above into concrete actions
        boolean result = loginPage.validateLoginHeading(text);
        assertTrue(result);
    }


    @When("User enters username")
    public void user_enters_username() throws Throwable {
        // Write code here that turns the phrase above into concrete actions
        boolean result = loginPage.enterUserEmail(dataMap);
        assertTrue(result);
    }


    @When("Click on {string} button")
    public void click_on_button(String button) throws Throwable {
        // Write code here that turns the phrase above into concrete actions
        boolean result = loginPage.validateRequestOTPButton(button);
        assertTrue(result);
    }


    @Then("User is able to see error message for entering invalid credential")
    public void user_is_able_to_see_error_message_for_entering_invalid_credential() throws Throwable {
        // Write code here that turns the phrase above into concrete actions
        boolean result = loginPage.validateErrorForInvalidEmail(dataMap);
        assertTrue(result);
    }

}
