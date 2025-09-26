package com.bs.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import com.bs.resources.BaseTest;
import com.swaglabs.AppiumFramework.Config;

import io.appium.java_client.MobileElement;
import io.appium.java_client.pagefactory.AndroidFindBy;

public class LoginPageObjects extends BaseTest{
	
	//we have to create one constructor for page object 
	

	
//public LoginPageObjects()  //constructor
	
	
	//{
		//PageFactory.initElements(new AppiumFieldDecorator(Config.driver), this); above 7.6 version
	//PageFactory.initElements(Config.driver, this);  
		
		
	//}	
	//=====================================================================================================
	//sendkeys username
	//@AndroidFindBy(accessibility = "test-Username")//if u use find by that is selenium related
	
	//private MobileElement usernameField_text;
	
	
	//public LoginPageObjects enter_username(String UserName) {
		
	//	sendkeys(usernameField_text, UserName);
		
	//	return this;

	//}
//===============================================================================================	

	//click on login button 
//	@AndroidFindBy(accessibility ="test-LOGIN")
  //  private MobileElement Login_Button;
	
		
	//public LoginPageObjects click_On_Loginbutton() {
		
	//click(Login_Button);
	//	return this; //here we r not returning top any page, need to sdaty and test on the sama page
	//	}
	
//get error msg text 
	
	//@AndroidFindBy(xpath = "//*[@text='Password is required']" )
	
	//private MobileElement Error_msg_txt;
	
	//public String get_actualerrormsg_text_when_enter_invalid_username() {
		
	//	return getAttribute( Error_msg_txt, "text"); //method type return is here text //text not TEXT
		
//	}

//}
	
	
	 public LoginPageObjects enter_username(String UserName) {
	        MobileElement usernameField = (MobileElement) Config.driver.findElementByAccessibilityId("test-Username");
	        usernameField.sendKeys(UserName);
	        return this;
	    }

	    // enter password
	    public LoginPageObjects enter_password(String Password) {
	        MobileElement passwordField = (MobileElement) Config.driver.findElementByAccessibilityId("test-Password");
	        passwordField.sendKeys(Password);
	        return this;
	    }

	    // click on login button
	    public LoginPageObjects click_On_Loginbutton() {
	        MobileElement loginBtn = (MobileElement) Config.driver.findElementByAccessibilityId("test-LOGIN");
	        loginBtn.click();
	        return this;
	    }

	    // get error message text
	    public String get_actualerrormsg_text_when_enter_invalid_username() {
	        MobileElement errorMsg = (MobileElement) Config.driver.findElementByXPath("//*[@text='Password is required']");
	        return errorMsg.getText();
	    }
}
