package com.testng.step_definitions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.testng.helpers.UserAction;
import com.testng.page_factories.GlobalItems;
import com.testng.page_factories.StartPage;
import com.testng.utils.RunSettings;
import com.testng.utils.World;

import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;

public class LogoutStep {

	// #### Mandatory declarations for each step
	private World world;
	private WebDriver driver;
	private WebDriverWait wait;
	private UserAction userAction;

	// #### Pages declarations
	private GlobalItems globalItems;
	private StartPage startPage;

	// #### Test Data

	public LogoutStep(World world) {
		this.world = world;
		this.driver = world.getDriver();
		userAction = new UserAction(this.driver);

		wait = new WebDriverWait(this.driver, RunSettings.globalTimeoutSecs);

		globalItems = new GlobalItems(this.driver);
		startPage = new StartPage(this.driver);
	}

	@When("^I logout from Confluence$")
	public void i_logout_from_Confluence() {
		userAction.clickAndWait(globalItems.profilePicture, 2);
		userAction.click(globalItems.logOut);

	}

	@Then("^I am navigated back to the login page$")
	public void i_am_navigated_back_to_the_login_page() {
		wait.until(ExpectedConditions.titleIs("Log in to continue - Log in with Atlassian account"));
	}

	@When("^I logout from Atlassian Start Page$")
	public void i_logout_from_Atlassian_Start_Page() {
		userAction.clickAndWait(startPage.profile,2);
		userAction.click(startPage.logOut);
	}

}
