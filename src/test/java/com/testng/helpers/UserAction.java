package com.testng.helpers;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.testng.utils.RunSettings;

public class UserAction {

	private WebDriver driver;
	private WebDriverWait wait;

	public UserAction(WebDriver driver) {
		this.driver = driver;
		wait = new WebDriverWait(this.driver, RunSettings.globalTimeoutSecs);
	}

	public void type(WebElement element, String text) {
		System.out.println("Typing " + text + "in " + element);
		wait.until(ExpectedConditions.visibilityOf(element));
		element.clear();
		element.sendKeys(text);
	}

	public void sendKeys(WebElement element, String text) {
		System.out.println("Sending keys " + text + "in " + element);
		wait.until(ExpectedConditions.visibilityOf(element));
		element.sendKeys(text);
	}

	public void sendKeysAndWait(WebElement element, String text, int secs) {
		System.out.println("Sending keys " + text + "in " + element + "and waiting " + secs + "secs.");
		wait.until(ExpectedConditions.visibilityOf(element));
		element.sendKeys(text);
		try {
			Thread.sleep(secs * 1000);
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	public void click(WebElement element) {
		System.out.println("Clicking " + element);
		wait.until(ExpectedConditions.elementToBeClickable(element));
		element.click();
	}

	public void clickAndWait(WebElement element, int secs) {
		System.out.println("Clicking" + element + "and waiting " + secs + "secs.");
		wait.until(ExpectedConditions.elementToBeClickable(element));
		element.click();
		try {
			Thread.sleep(secs * 1000);
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	// public void check (String element) {
	// TO DO:
	// }

	// public void uncheck (String element) {
	// TO DO:
	// }

	// public void select (String element, String option) {
	// TO DO:
	// }

}
