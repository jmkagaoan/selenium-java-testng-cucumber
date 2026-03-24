package com.testng.utils;

import java.time.Instant;

// Static variables for the run which is set ONLY in the runners. 
//This variables should not be changed in other palces across the run to avoid concurrent issues during parallel execution.
public class RunSettings {

	public static String baseUrl;
	public static String browser;
	public static  String screenshotsDir = System.getProperty("user.dir") + "\\target\\screenshots\\";
	public static boolean takeScreenshots = true;
	public static boolean takeScreenshotsWhenPass = false;
	public static final int globalTimeoutSecs = 60;
	public static final long runUid = Instant.now().getEpochSecond();

}
