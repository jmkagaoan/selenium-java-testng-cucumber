package com.testng.utils;

import java.util.UUID;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;

import com.testng.test_data.AccountDetails;

// Dependency Injection Class. Data and methods that needs to be shared by all steps can be put here.
public class World {

	private AccountDetails accountDetails;
	private WebDriver driver;
	private UUID scenarioUId;

	public String pageURL;
	public AccountDetails currentLoggedInUser;

	// Set scenario ID and Driver every scenario. To be shared across all steps.
	public World() {
		scenarioUId = UUID.randomUUID();
		setDriver();
	}

	// Method to retrieve account details.
	public AccountDetails getAccountDetails(String account) {

		accountDetails = new AccountDetails(account);

		return accountDetails;
	}

	// Driver factory. Did Chrome and Firefox for now for demonstration.
	private void setDriver() {
		ChromeOptions options;

		switch (RunSettings.browser.toUpperCase()) {

		case "FIREFOX":
			System.setProperty("webdriver.gecko.driver", "src//test//resources//geckodriver.exe");
			driver = new FirefoxDriver();
			break;
		case "CHROME":
			System.setProperty("webdriver.chrome.driver", "src//test/resources//chromedriver.exe");
			options = new ChromeOptions();
			options.addArguments("start-maximized");
			driver = new ChromeDriver(options);
			break;
		case "IE":
			// TO DO:
			break;
		case "EDGE":
			// TO DO:
			break;
		case "SAFARI":
			// TO DO:
			break;
		default:
			System.setProperty("webdriver.chrome.driver", "src//test/resources//chromedriver.exe");
			options = new ChromeOptions();
			options.addArguments("start-maximized");
			driver = new ChromeDriver(options);
		}
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(RunSettings.globalTimeoutSecs / 10, TimeUnit.SECONDS);
		driver.manage().timeouts().pageLoadTimeout(RunSettings.globalTimeoutSecs, TimeUnit.SECONDS);

	}

	public WebDriver getDriver() {
		return this.driver;
	}

	public void quitDriver() {
		this.driver.quit();

	}

	// method to get scenario ID. This can be used to attach to names to trace
	// objects with the scenario run.
	public UUID getScenarioUId() {
		return this.scenarioUId;
	}

}
