package com.swaglabs.AppiumFramework;

import io.appium.java_client.MobileElement;
import io.appium.java_client.android.AndroidDriver;

public class Config {
	//Driver initailization
	
	
	public static  AndroidDriver<MobileElement> driver = null; 
	
	
	
	//Reusability –
	//Driver initialization (capabilities, URL, timeouts, etc.) is common for all tests.
	//If you repeat it in each test, it becomes duplicate code. By keeping it in one class (Config), all tests can reuse it.
	// Later, if you add support for iOS or multiple Android devices, you can extend the same Config class, instead of rewriting from scratch.

}
