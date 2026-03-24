package com.testng.page_factories;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;

import com.testng.helpers.UserAction;

public class LoginPage {

	// #### Mandatory declarations for each page
	private WebDriver driver;
	private UserAction userAction;

	@FindBy(how = How.ID, using = "username")
	public WebElement userName;

	@FindBy(how = How.ID, using = "login-submit")
	public WebElement continueButton;

	@FindBy(how = How.ID, using = "password")
	public WebElement password;

	public LoginPage(WebDriver driver) {
		this.driver = driver;
		userAction = new UserAction(this.driver);
		PageFactory.initElements(this.driver, this);
	}

	public void loginUsingAccount(String userNameString, String passwordString) {
		userAction.type(userName, userNameString);
		userAction.click(continueButton);
		userAction.type(password, passwordString);
		userAction.click(continueButton);
	}
}
