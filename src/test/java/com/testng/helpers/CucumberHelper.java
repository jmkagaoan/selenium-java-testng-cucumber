package com.testng.helpers;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import com.testng.utils.RunSettings;
import com.testng.utils.World;
import com.cucumber.listener.Reporter;
import com.google.common.io.Files;

import cucumber.api.Scenario;
import cucumber.api.java.After;
import cucumber.api.java.Before;

public class CucumberHelper {

	private World world;
	private WebDriver driver;

	public CucumberHelper(World world) {
		this.world = world;
		this.driver = world.getDriver();
	}

	@Before
	public void scenarioSetup(Scenario scenario) {
		System.out.println("Starting Scenario: " + scenario.getName());

	}

	@After
	public void scenarioTearDown(Scenario scenario) throws IOException {
		if (scenario.isFailed()) {
			if (RunSettings.takeScreenshots) {
				takeScreenshotForExtentReport(scenario.getName());
			}
		} else if (scenario.getStatus().equalsIgnoreCase("passed")) {

			if (RunSettings.takeScreenshots && RunSettings.takeScreenshotsWhenPass) {
				takeScreenshotForExtentReport(scenario.getName());
			}

		}
		world.quitDriver();
		System.out.println("Scenario Ended: " + scenario.getName());

	}

	// Method for taking screenshots and adding to Extent Report.
	// This can be made into a utility, too.
	public void takeScreenshotForExtentReport(String scenarioName) throws IOException {
		TakesScreenshot scrShot = ((TakesScreenshot) driver);
		File SrcFile = scrShot.getScreenshotAs(OutputType.FILE);
		System.out.println("Scenario Ended: " + scenarioName);
		String destFilePath = RunSettings.screenshotsDir + RunSettings.runUid + " - " + scenarioName + " - "
				+ world.getScenarioUId() + " - " + ".jpg";
		File DestFile = new File(destFilePath);
		Files.move(SrcFile, DestFile);
		Reporter.addScreenCaptureFromPath(destFilePath);
	}

}
