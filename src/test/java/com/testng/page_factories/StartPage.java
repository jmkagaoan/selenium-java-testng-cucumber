package com.testng.page_factories;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;

import com.testng.helpers.UserAction;

public class StartPage {

	// #### Mandatory declarations for each page
	private WebDriver driver;
	private UserAction userAction;

	@FindBy(how = How.XPATH, using = "//div[contains(text(),'Confluence')]")
	public WebElement confluenceBox;

	@FindBy(how = How.XPATH, using = "//div[@data-test-id = 'user-menu']")
	public WebElement profile;

	@FindBy(how = How.XPATH, using = "//span[@data-test-id = 'logout']")
	public WebElement logOut;

	public StartPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(this.driver, this);
		userAction = new UserAction(this.driver);
	}
}
