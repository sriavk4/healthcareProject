package com.bs.resources;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.URL;
import java.time.Duration;
import java.util.Properties;
import java.util.concurrent.TimeUnit;

//import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import com.swaglabs.AppiumFramework.Config;

import io.appium.java_client.MobileElement;
import io.appium.java_client.android.AndroidDriver;

public class BaseTest {
	
	public static Properties prop ;
	
	
	//here we used common used properties
	@Parameters({"platformName","deviceName"})
	@BeforeTest
	   public void testApp(
	            @Optional("Android") String platformName,
	            @Optional("emulator-5554") String deviceName) throws IOException {
		
		prop = new Properties();
		FileInputStream fis = new FileInputStream(System.getProperty("user.dir")+"/src/main/resources/config.properties");
		prop.load(fis);
		
		String AndroidAppAutomationName= prop.getProperty("AndroidAppAutomationName"); //**in the Base class no hardcoded
		String AndroidAppPackageName =prop.getProperty("AndroidAppPackageName");
		String AndroidAppActivityName= prop.getProperty("AndroidAppActivityName");
		String AppiumURL= prop.getProperty("AppiumURL");
		
		
        DesiredCapabilities caps = new DesiredCapabilities();
        caps.setCapability("platformName", platformName); //as we should not hardcoded in base class for that .properties file use 
        caps.setCapability("deviceName", deviceName);//these re noyt standared these might in future so common file only added 
        //caps.setCapability("platformVersion", "16.0");
        caps.setCapability("automationName", AndroidAppAutomationName);
        caps.setCapability("appPackage", AndroidAppPackageName);
        caps.setCapability("appActivity",AndroidAppActivityName);
   

        // Connect Appium Desktop server (v1 requires /wd/hub)
        
        Config.driver = new AndroidDriver<MobileElement>(new URL(AppiumURL), caps);
        
        //URI url = new URI ("http://127.0.0.1:4723/wd/hub"); //for latest version
        
       // driver  = new AndroidDriver(url.toURL(),capabilities);

        Config.driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS); //I need to just assign this config to driver

            }
	//==========================================================================
//	public void waitforvisibilityofElement(MobileElement element)
//	{
		
	//	WebDriverWait wait = new WebDriverWait(Config.driver,25);//in selenium 3 version webdriver is not there so directly i can give int seconds
		
	//	wait.until(ExpectedConditions.visibilityOf(element));
		
		
		
//	}
//	public void click(MobileElement element) {
		
//		waitforvisibilityofElement(element);
 //	   element.click();
 //	   }
    
//public void sendkeys(MobileElement element, String txt) {
//	 waitforvisibilityofElement(element);
 //   element.sendKeys(txt);
	
	
	
//}
//public String getAttribute(MobileElement element, String attribute) {
	
//	 waitforvisibilityofElement(element);
  // return element.getAttribute(attribute);
	




		
		
//	}

//@AfterTest
//public void teardown() {
	
//	System.out.println("App Closed Succeeessfully");
	
	
//}

	}
	
	
	
	
	
	
	
	
	
	
	
	

	
	
	
	


