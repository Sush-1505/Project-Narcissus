package com.BDD_HRM.stepdefinations;

import com.BDD_HRM.pages.Login_page;

import base_package.base_class;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginPage_steps {

	@Given("Browser is opened and url is launched")
	public void openBrowserAndUrl() throws InterruptedException {
		
		base_class.openBrowser("chrome");
		base_class.launchUrl("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		base_class.maxWindow();
		Thread.sleep(2000);
		
	}
	
	@When("user enter correct username")
	public void enterUserName() {
		Login_page a=new Login_page();
		a.enterUserName();
	}
	@And("user enter correct password")
	public void enterPassword() {

		Login_page a=new Login_page();
		a.enterPassword();
		
	}
	@Then("user must logged in")
	public void loginClick() throws InterruptedException {
		Login_page a=new Login_page();
		a.loginButtonClick();
		Thread.sleep(2000);
		base_class.closeBrowser();
	}
	
}
