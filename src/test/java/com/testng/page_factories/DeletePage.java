package com.testng.page_factories;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;

import com.testng.helpers.UserAction;

public class DeletePage {

	// #### Mandatory declarations for each page
	private WebDriver driver;
	private UserAction userAction;

	@FindBy(how = How.ID, using = "confirm")
	public WebElement okButton;

	public DeletePage(WebDriver driver) {
		this.driver = driver;
		userAction = new UserAction(this.driver);
		PageFactory.initElements(this.driver, this);
	}

}
