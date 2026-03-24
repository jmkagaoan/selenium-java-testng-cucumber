package com.testng.step_definitions;

import java.util.List;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.testng.helpers.UserAction;
import com.testng.page_factories.AddPagePage;
import com.testng.page_factories.DeletePage;
import com.testng.page_factories.GlobalCreateDialog;
import com.testng.page_factories.GlobalItems;
import com.testng.page_factories.RestrictionsDialog;
import com.testng.page_factories.ViewPagePage;
import com.testng.utils.RunSettings;
import com.testng.utils.World;

import cucumber.api.DataTable;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;

public class ModifyRestrictionStep {

	// #### Mandatory declarations for each step
	private World world;
	private WebDriver driver;
	private WebDriverWait wait;
	private UserAction userAction;

	// #### Pages declarations
	private GlobalItems globalItems;
	private GlobalCreateDialog globalCreateModal;
	private AddPagePage addPage;
	private ViewPagePage viewPage;
	private RestrictionsDialog restrictionsDialog;
	private DeletePage deletePage;

	// #### Test Data

	public ModifyRestrictionStep(World world) {
		this.world = world;
		this.driver = world.getDriver();
		userAction = new UserAction(this.driver);

		wait = new WebDriverWait(this.driver, RunSettings.globalTimeoutSecs);

		globalItems = new GlobalItems(this.driver);
		globalCreateModal = new GlobalCreateDialog(this.driver);
		addPage = new AddPagePage(this.driver);
		viewPage = new ViewPagePage(this.driver);
		restrictionsDialog = new RestrictionsDialog(this.driver);
		deletePage = new DeletePage(this.driver);
	}

	@When("^I create a \"([^\"]*)\" in \"([^\"]*)\" Space$")
	public void i_create_a_in_Space(String globalItem, String space) {
		userAction.click(globalItems.createGlobalItem);
		globalCreateModal.createGlobalItem(space, globalItem);
	}

	@When("^I enter Page Title starting with \"([^\"]*)\"$")
	public void i_enter_Page_Title_starting_with(String pageTitlePrefix) {
		wait.until(ExpectedConditions.elementToBeClickable(addPage.pageTitle));
		userAction.sendKeys(addPage.pageTitle,
				pageTitlePrefix + " - " + RunSettings.runUid + " - " + world.getScenarioUId());
	}

	@When("^I publish my page$")
	public void i_publish_my_page() {
		userAction.clickAndWait(addPage.publishButton, 5);
		wait.until(ExpectedConditions.elementToBeClickable(viewPage.addComment));
	}

	@When("^I retrieve the URL of my page$")
	public void i_retrieve_the_URL_of_my_page() {
		wait.until(ExpectedConditions.visibilityOf(viewPage.restrictionsIcon));
		wait.until(ExpectedConditions.elementToBeClickable(viewPage.restrictionsIcon));
		world.pageURL = driver.getCurrentUrl();
	}

	@When("^I navigate to the page created above$")
	public void i_navigate_to_the_page_created_above() {
		// Write code here that turns the phrase above into concrete actions
		driver.get(world.pageURL);
	}

	@When("^I click on the restrictions Icon$")
	public void i_click_on_the_restrictions_Icon() {
		userAction.click(viewPage.restrictionsIcon);
	}

	@Then("^I \"(can|cannot)\" modify restrictions$")
	public void i_modify_restrictions(String arg1) {
		if (arg1.equalsIgnoreCase("can")) {
			wait.until(ExpectedConditions.elementToBeClickable(restrictionsDialog.restrictionsDropDown));
			wait.until(ExpectedConditions.invisibilityOfElementLocated(restrictionsDialog.restrictionsInfoMessageBy));
		} else {
			wait.until(ExpectedConditions.textToBePresentInElement(restrictionsDialog.restrictionsInfoMessage,
					"You're not allowed to change these restrictions. It's either due to edit restrictions on the page, or permissions settings for this space."));
			wait.until(ExpectedConditions.elementToBeClickable(restrictionsDialog.restrictionsDropDown));
		}
	}

	@When("^I click cancel$")
	public void i_click_cancel() {
		userAction.click(restrictionsDialog.restrictionsCancelButton);
	}

	@When("^I delete the page$")
	public void i_delete_the_page() {
		userAction.clickAndWait(viewPage.tripleDots,2);
		userAction.click(viewPage.delete);
	}

	@When("^I confirm that I want to delete the page$")
	public void i_confirm_that_I_want_to_delete_the_page() {
		userAction.clickAndWait(deletePage.okButton,3);
	}

	@When("^I change the restriction to \"(Anyone can view and edit|Editing restricted|Viewing and editing restricted)\"$")
	public void i_change_the_restriction_to_Editing_restricted(String restrictionOption) {
		// Write code here that turns the phrase above into concrete actions
		restrictionsDialog.changeRestrictionOptionTo(restrictionOption);
	}

	@When("^I can add the below users or group with their access in \"(Anyone can view and edit|Editing restricted|Viewing and editing restricted)\" restrictions with \"(Can view|Can edit|Can view and edit)\" page access$")
	public void i_can_add_the_below_users_or_group_with_their_access_in_restrictions_with_page_access(
			String restrictionOption, String pageAccess, DataTable dt) {
		List<Map<String, String>> userList = dt.asMaps(String.class, String.class);
		restrictionsDialog.addUsersinRestrictions(restrictionOption, pageAccess, userList);
	}

	@When("^I apply the change$")
	public void i_apply_the_change() {
		userAction.clickAndWait(restrictionsDialog.restrictionsApplyButton, 3);
	}

	@Then("^I can see the restriction is set to \"(Anyone can view and edit|Editing restricted|Viewing and editing restricted)\"$")
	public void i_can_see_the_restriction_is_set_to(String expectedString) {
		// Write code here that turns the phrase above into concrete actions
		wait.until(
				ExpectedConditions.textToBePresentInElement(restrictionsDialog.restrictionsDropDown, expectedString));
	}

	@Then("^I can find the below users or group with their access in \"(Editing restricted|Viewing and editing restricted)\" restrictions$")
	public void i_can_find_the_below_users_or_group_with_their_access_in_restrictions(String restrictionOption,
			DataTable dt) {
		List<Map<String, String>> userList = dt.asMaps(String.class, String.class);
		restrictionsDialog.verifyIfUsersAreInTable(restrictionOption, userList);
	}

	@When("^I can find my user in the list of users in \"(Editing restricted|Viewing and editing restricted)\" restrictions with \"(Can edit|Can view and edit)\" access$")
	public void i_can_find_my_user_in_the_list_of_users_in_restrictions_with_access(String tableOf,
			String expectedAccess) throws Throwable {
		restrictionsDialog.verifyUserIsInTableWithCorrectAccess(tableOf, world.currentLoggedInUser.fullName,
				expectedAccess);
	}
	
	@Then("^I am navigated to the \"([^\"]*)\" Home Page$")
	public void i_am_navigated_to_the_Home_Page(String spaceName) {
	    // Write code here that turns the phrase above into concrete actions
		wait.until(ExpectedConditions.titleIs(spaceName + " - Confluence"));
	}

}
