package com.testng.page_factories;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;

import com.testng.helpers.UserAction;

public class ViewPagePage {

	// #### Mandatory declarations for each page
	private WebDriver driver;
	private UserAction userAction;

	@FindBy(how = How.ID, using = "tools-menu-trigger")
	public WebElement tripleDots;

	@FindBy(how = How.XPATH, using = "//button[@data-test-id = 'restrictions.dialog.button']")
	public WebElement restrictionsIcon;

	@FindBy(how = How.ID, using = "action-remove-content-link")
	public WebElement delete;
	
	@FindBy(how = How.XPATH, using = "//div[@data-test-id = 'add-comment-button']")
	public WebElement addComment;

	public ViewPagePage(WebDriver driver) {
		this.driver = driver;
		userAction = new UserAction(this.driver);
		PageFactory.initElements(this.driver, this);
	}
}
