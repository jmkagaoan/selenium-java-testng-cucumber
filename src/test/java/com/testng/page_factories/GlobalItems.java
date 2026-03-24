package com.testng.page_factories;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;

import com.testng.helpers.UserAction;

public class GlobalItems {

	// #### Mandatory declarations for each page
	private WebDriver driver;
	private UserAction userAction;

	@FindBy(how = How.ID, using = "profileGlobalItem")
	public WebElement profilePicture;

	@FindBy(how = How.ID, using = "createGlobalItem")
	public WebElement createGlobalItem;

	@FindBy(how = How.XPATH, using = "//a[@href='/wiki/logout.action']")
	public WebElement logOut;

	public GlobalItems(WebDriver driver) {
		this.driver = driver;
		userAction = new UserAction(this.driver);
		PageFactory.initElements(this.driver, this);
	}

}
