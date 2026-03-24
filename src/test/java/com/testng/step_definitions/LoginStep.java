package com.testng.step_definitions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.testng.helpers.UserAction;
import com.testng.page_factories.LoginPage;
import com.testng.page_factories.StartPage;
import com.testng.test_data.AccountDetails;
import com.testng.utils.RunSettings;
import com.testng.utils.World;
import com.cucumber.listener.Reporter;

import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;

public class LoginStep {

	// #### Mandatory declarations for each step
	private World world;
	private WebDriver driver;
	private WebDriverWait wait;
	private UserAction userAction;

	// #### Pages declarations
	private LoginPage loginPage;
	private StartPage startPage;

	// #### Test Data
	private AccountDetails accountdetails;

	public LoginStep(World world) {
		this.world = world;
		this.driver = world.getDriver();
		userAction = new UserAction(this.driver);

		wait = new WebDriverWait(this.driver, RunSettings.globalTimeoutSecs);

		loginPage = new LoginPage(this.driver);
		startPage = new StartPage(this.driver);
	}

	@Given("^I navigate to login page$")
	public void i_navigate_to_login_page() {
		// Write code here that turns the phrase above into concrete actions
		Reporter.addStepLog("BROWSER: " + RunSettings.browser);
		driver.get(RunSettings.baseUrl + "/login");
	}

	@When("^I login as \"([^\"]*)\"$")
	public void i_login_as(String account) {
		accountdetails = world.getAccountDetails(account);
		loginPage.loginUsingAccount(accountdetails.userName, accountdetails.password);
		world.currentLoggedInUser = accountdetails;
	}

	@Then("^I am navigated to the Atlassian Start Page$")
	public void i_am_navigated_to_the_Atlassian_Start_Page() {
		wait.until(ExpectedConditions.titleIs("Atlassian | Start page"));
	}

	@When("^I click Confluence$")
	public void i_click_Confluence() {
		userAction.clickAndWait(startPage.confluenceBox, 2);
	}

	@Then("^I am navigated to the Confluence Activity Feed$")
	public void i_am_navigated_to_the_Confluence_Activity_Feed() {
		wait.until(ExpectedConditions.titleIs("Activity feed - Confluence"));
	}

}
