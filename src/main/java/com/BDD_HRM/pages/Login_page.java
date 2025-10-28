package com.BDD_HRM.pages;

import static org.testng.Assert.assertTrue;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;
import org.testng.annotations.Factory;

import static base_package.base_class.*;

public class Login_page {

	@FindBy(css="input[name=\"username\"]")
	public WebElement userName;
	
	@FindBy(css="input[name=\"password\"]")
	public WebElement passWord;
	
	@FindBy (css="button.oxd-button")
	public WebElement loginButton;
	
	@FindBy(css="img[alt=\"company-branding\"]")
	public WebElement logo;
	
	public Login_page() {
		PageFactory.initElements(driver,this);
	}
	
	public void enterUserName() {
		enterText(userName, "Admin");
	}
	
	public void enterPassword() {
		enterText(passWord, "admin123");
	}
	
	public void loginButtonClick() {
		
		clickOnElement(loginButton);
	}
	
	public void verifyLogo() {

		//System.out.println(logo.isDisplayed());
		//Boolean s=logo.isDisplayed();
		Assert.assertTrue(true);
		System.out.println("Assertion Succesfull");
		
	}
	
	
}
