package com.orangehrm.stepdefinitions;

import com.orangehrm.pages.DashboardPage;
import com.orangehrm.pages.LoginPage;
import com.orangehrm.utils.BaseTest;
import com.orangehrm.utils.ConfigReader;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

public class LoginSteps extends BaseTest {

    private LoginPage loginPage;
    private DashboardPage dashboardPage;

    @Given("the user is on the login page")
    public void theUserIsOnTheLoginPage() {
        setup();
        loginPage = new LoginPage(driver);
        dashboardPage = new DashboardPage(driver);
    }

    @When("the user enters valid username and password")
    public void theUserEntersValidUsernameAndPassword() {
        loginPage.enterUsername(ConfigReader.getProperty("username"));
        loginPage.enterPassword(ConfigReader.getProperty("password"));
    }

    @When("clicks on the login button")
    public void clicksOnTheLoginButton() {
        loginPage.clickLogin();
    }

    @Then("the user should be redirected to the dashboard")
    public void theUserShouldBeRedirectedToTheDashboard() {
        Assert.assertTrue(dashboardPage.isDashboardDisplayed());
        teardown();
    }
}
