package com.testng.page_factories;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;

import com.testng.helpers.UserAction;

public class AddPagePage {

	// #### Mandatory declarations for each page
	private WebDriver driver;
	private UserAction userAction;

	@FindBy(how = How.XPATH, using = "//textarea[@data-test-id = 'editor-title']")
	public WebElement pageTitle;

	@FindBy(how = How.ID, using = "publish-button")
	public WebElement publishButton;

	public AddPagePage(WebDriver driver) {
		this.driver = driver;
		userAction = new UserAction(this.driver);
		PageFactory.initElements(this.driver, this);
	}

}
