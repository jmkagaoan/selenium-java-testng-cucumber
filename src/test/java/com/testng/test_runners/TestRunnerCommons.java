package com.testng.test_runners;

import com.testng.utils.RunSettings;

public class TestRunnerCommons {

	public void setBrowser(String browser) {

		RunSettings.browser = browser;

	}

	public void setBaseURL(String environment) {

		switch (environment.toUpperCase()) {

		case "PROD":
			RunSettings.baseUrl = "https://id.atlassian.com";
		case "TEST":
			RunSettings.baseUrl = "https://id.atlassian.com";
		default:
			RunSettings.baseUrl = "https://id.atlassian.com";
		}

	}

}
