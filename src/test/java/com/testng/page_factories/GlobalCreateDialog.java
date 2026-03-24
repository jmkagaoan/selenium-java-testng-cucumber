package com.testng.page_factories;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.testng.helpers.UserAction;
import com.testng.utils.RunSettings;

public class GlobalCreateDialog {

	// #### Mandatory declarations for each page
	private WebDriver driver;
	private UserAction userAction;
	private WebDriverWait wait;

	@FindBy(how = How.CSS, using = "a.select2-choice")
	public WebElement selectSpace;

	@FindBy(how = How.XPATH, using = "//button[@data-test-id = 'create-dialog-create-button']")
	public WebElement createButton;

	@FindBy(how = How.XPATH, using = "//div[@class = 'template-name' and contains(text(),'Blank page')]")
	public WebElement blankSpaceItem;

	@FindBy(how = How.CSS, using = ".select2-input")
	public WebElement select2Search;

	@FindBy(how = How.CSS, using = "li.select2-highlighted")
	public WebElement select2SearchHighlighted;

	public GlobalCreateDialog(WebDriver driver) {
		this.driver = driver;
		userAction = new UserAction(this.driver);
		PageFactory.initElements(this.driver, this);
		wait = new WebDriverWait(this.driver, RunSettings.globalTimeoutSecs);
	}

	public void createGlobalItem(String space, String item) {
		userAction.click(selectSpace);
		userAction.sendKeys(select2Search, space);
		wait.until(ExpectedConditions.textToBePresentInElement(select2SearchHighlighted, space));
		select2Search.sendKeys(Keys.ENTER);
		userAction.click(createButton);
		userAction.click(blankSpaceItem);

	}

}
