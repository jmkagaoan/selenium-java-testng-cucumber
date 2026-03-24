package com.testng.test_runners;

import java.io.File;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.cucumber.listener.ExtentProperties;
import com.cucumber.listener.Reporter;

import cucumber.api.CucumberOptions;
import cucumber.api.testng.CucumberFeatureWrapper;
import cucumber.api.testng.TestNGCucumberRunner;

@CucumberOptions(features = "src\\test\\features", glue = { "com.testng.step_definitions\", \"com.testng.helpers" }, tags = { "@Restrictions" }, plugin = {
		"com.cucumber.listener.ExtentCucumberFormatter:" })
public class TestRunnerFirefox {

	private TestNGCucumberRunner testNGCucumberRunner;

	private TestRunnerCommons testRunnerCommon = new TestRunnerCommons();

	@Parameters({ "browser", "environment" })
	@BeforeClass(alwaysRun = true)
	public void setRun(@Optional("FIREFOX") String browser, @Optional("test") String environment) {
		testNGCucumberRunner = new TestNGCucumberRunner(this.getClass());
		testRunnerCommon.setBrowser(browser);
		testRunnerCommon.setBaseURL(environment);
		ExtentProperties extentProperties = ExtentProperties.INSTANCE;
		extentProperties.setReportPath("target/cucumber-reports/report - " + browser + " - " + environment + ".html");

	}

	@Test(groups = "cucumber", description = "Runs cucumber Features", dataProvider = "features")
	public void feature(CucumberFeatureWrapper cucumberFeature) {
		testNGCucumberRunner.runCucumber(cucumberFeature.getCucumberFeature());
	}

	@DataProvider
	public Object[][] features() {
		return testNGCucumberRunner.provideFeatures();
	}

	@AfterClass(alwaysRun = true)
	public void testDownClass() {
		testNGCucumberRunner.finish();
	}

	@AfterClass
	public static void writeExtentReport() {
		Reporter.loadXMLConfig(new File("config/report.xml"));

	}

}