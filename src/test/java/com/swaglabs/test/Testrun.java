package com.swaglabs.test;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.time.Duration;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.WebElement;
//import java.net.URL;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.bs.pages.LoginPageObjects;
import com.bs.resources.BaseTest;
import com.swaglabs.AppiumFramework.Config;

import io.appium.java_client.MobileBy;
import io.appium.java_client.MobileElement;
import io.appium.java_client.android.AndroidDriver;
//import io.appium.java_client.android.options.UiAutomator2Options;

public class Testrun extends BaseTest{
	
	//AndroidDriver<MobileElement> driver = null;  //Base class lo config chesa
	
	LoginPageObjects LoginPage; //we have to defina login page globally
	
	@BeforeMethod
	
	public void Beforemethod() {
		
		LoginPage = new LoginPageObjects();
		}
	
	 @Test
	 

	 
	 
	    public void test_login_Invalid_username() //before running this test the above 
	                                             //required login page objects need for every test. 
	    {
		  SoftAssert Assert = new SoftAssert();//here i am using testng annotation which is softassert tto compare
			// get all methods from login page
		  LoginPage.enter_username("StandaredUsername");
		  
		  //=============================================================================================  
		  //now we no need to require the below username code as we already have the loginpage enterusername method
		  
		 // WebElement usernameField_txt = Config.driver.findElement(MobileBy.AndroidUIAutomator("new UiSelector().text(\"Username\")"));
		 // usernameField_txt.click();
		 // usernameField_txt.sendKeys("StandaredUsername");
		 //======================================================================================== 
		  
		  
		  LoginPage.click_On_Loginbutton(); //we r just clicking so not passing any value tahts y we not giving "" to pass 
		  //=========================================================================== 
		  // now we don't need this 
		  //Config.driver.findElement(MobileBy.AccessibilityId("test-LOGIN")).click();
		  //================================================================================= 
		  
		 
		  
		  
		  String expectederrormsg_text ="Password is required"; // we need this to compare 
		  String actualerrormsg_text =  LoginPage.get_actualerrormsg_text_when_enter_invalid_username(); //we r just using properties from login method
		  
		  Assert.assertEquals(actualerrormsg_text, expectederrormsg_text);
		 
		  
		  System.out.println("actual Error msg Text ="+actualerrormsg_text+"  --  Expected error msg Text ="+ expectederrormsg_text);
		  
}
	 
		@AfterTest
		public void teardown() {
			
			
			if (Config.driver != null)
			{
				Config.driver.quit();
			}
	  
}}