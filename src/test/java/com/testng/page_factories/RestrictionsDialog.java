package com.testng.page_factories;

import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import com.testng.helpers.UserAction;

public class RestrictionsDialog {

	// #### Mandatory declarations for each page
	private WebDriver driver;
	private UserAction userAction;

	private WebDriverWait wait;

	@FindBy(how = How.XPATH, using = "//span[contains(text(), \"You're not allowed to change these restrictions.\")]")
	public WebElement restrictionsInfoMessage;

	@FindBy(how = How.XPATH, using = "//div[@data-test-id = 'restrictions-value-container']")
	public WebElement restrictionsDropDown;

	@FindBy(how = How.XPATH, using = "//span[contains(text(),'Cancel')]")
	public WebElement restrictionsCancelButton;

	@FindBy(how = How.XPATH, using = "//span[contains(text(),'Apply')]")
	public WebElement restrictionsApplyButton;

	@FindBy(how = How.XPATH, using = "//span[contains(text(),'Add')]")
	public WebElement restrictionsAddButton;

	@FindBy(how = How.XPATH, using = "//span[contains(text(),'Anyone can view and edit')]")
	public WebElement NoRestrictionOption;

	@FindBy(how = How.XPATH, using = "//span[contains(text(),'Editing restricted')]")
	public WebElement EditingRestrictedOption;

	@FindBy(how = How.XPATH, using = "//span[contains(text(),'Viewing and editing restricted')]")
	public WebElement ViewingRestrictedOption;

	@FindBy(how = How.ID, using = "react-select-restrictions.user-search-input")
	public WebElement select2UserToAdd;

	@FindBy(how = How.CSS, using = "div.fabric-user-picker__menu")
	public WebElement selectUserSearchResult;

	@FindBy(how = How.XPATH, using = "//div[@data-test-id = 'restrictions-dialog.panel.restrict-edit']/div/table/tbody")
	public WebElement restrictEditWebTable;

	@FindBy(how = How.XPATH, using = "//div[@data-test-id = 'restrictions-dialog.panel.restrict-view']/div/table/tbody")
	public WebElement restrictViewAndEditWebTable;

	@FindBy(how = How.XPATH, using = "/descendant::div[contains(@class, \"singleValue\")][2]")
	public WebElement accessDropDown;

	@FindBy(how = How.XPATH, using = "//div[contains(@id, 'option-0')]/span[contains(text(),'Can view')]")
	public WebElement canViewAccess;

	@FindBy(how = How.XPATH, using = "//div[contains(@id, 'option-1')]/span[contains(text(),'Can view and edit')]")
	public WebElement canViewAndEditAccess;

	public By restrictionsInfoMessageBy = By
			.xpath("//span[contains(text(), \"You're not allowed to change these restrictions.\")]");

	public RestrictionsDialog(WebDriver driver) {
		this.driver = driver;
		userAction = new UserAction(this.driver);
		PageFactory.initElements(this.driver, this);
	}

	public void changeRestrictionOptionTo(String option) {

		userAction.click(restrictionsDropDown);

		switch (option) {

		case "Anyone can view and edit":
			userAction.clickAndWait(NoRestrictionOption, 3);
			break;
		case "Editing restricted":
			userAction.clickAndWait(EditingRestrictedOption, 3);
			break;
		case "Viewing and editing restricted":
			userAction.clickAndWait(ViewingRestrictedOption, 3);
			break;
		default:
			System.out.println("Option not available setting to no restiction");
			Assert.assertEquals(option, "Option not applicable");
			break;
		}

	}

	// Add users in selected restriction option.
	// restrictionOption = Anyone can view and edit, Editing restricted, Viewing and
	// editing restricted
	// pageAccess = Can view, Can view and Edit. This one is only relevant if
	// restrictionOption is Viewing and editing restricted.
	// userList = List of users to be added.
	public void addUsersinRestrictions(String restrictionOption, String pageAccess,
			List<Map<String, String>> userList) {

		for (int i = 0; i < userList.size(); i++) {
			System.out.println("sending keys");
			userAction.sendKeysAndWait(select2UserToAdd, userList.get(i).get("user or group"), 2);
			select2UserToAdd.sendKeys(Keys.ENTER);
		}

		if (restrictionOption.equalsIgnoreCase("Viewing and editing restricted")) {
			userAction.click(accessDropDown);
			switch (pageAccess) {
			case "Can view":
				userAction.click(canViewAccess);
				break;
			case "Can view and edit":
				userAction.click(canViewAndEditAccess);
				break;
			default:
				System.out.println("Option not available setting to no restiction");
				Assert.assertEquals(pageAccess, "Option not applicable");
				break;
			}

		}
		userAction.click(restrictionsAddButton);
	}

	// Verify if list of users are in the restrictions dialog webTable
	// tableOf = Editing restricted or Viewing and editing restricted. this is used
	// for knowing which webtable to check
	// userList = list of users to be checked.
	public void verifyIfUsersAreInTable(String tableOf, List<Map<String, String>> userList) {
		for (int i = 0; i < userList.size(); i++) {
			System.out.println("Looking for user: " + userList.get(i).get("user or group"));
			System.out.println("Looking for access: " + userList.get(i).get("page access"));

			verifyUserIsInTableWithCorrectAccess(tableOf, userList.get(i).get("user or group"),
					userList.get(i).get("page access"));

		}
	}

	// Verify if 1 user are in the restrictions dialog webTable
	// webTable = Editing restricted or Viewing and editing restricted. this is used
	// for knowing which webtable to check
	// expectedUser = user to be checked.
	// expectedAccess = page access of the user to be checked
	public void verifyUserIsInTableWithCorrectAccess(String webTable, String expectedUser, String expectedAccess) {
		boolean userFound = false;
		int numOfRows = 0;
		List<WebElement> rows = null;
		List<WebElement> columns;

		if (webTable.contentEquals("Editing restricted")) {
			rows = restrictEditWebTable.findElements(By.tagName("tr"));

		} else if (webTable.contentEquals("Viewing and editing restricted")) {
			rows = restrictViewAndEditWebTable.findElements(By.tagName("tr"));
		}

		numOfRows = rows.size();
		for (int i = 0; i < numOfRows; i++) {

			columns = rows.get(i).findElements(By.tagName("td"));

			if (expectedUser.contentEquals(columns.get(0).getText())) {
				userFound = true;
				Assert.assertEquals(columns.get(0).getText(), expectedUser);
				Assert.assertEquals(columns.get(1).getText(), expectedAccess);
			}

		}

		Assert.assertTrue(userFound);
	}

}
