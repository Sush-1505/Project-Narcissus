package login_page;

import static base_package.base_class.*;

import org.testng.annotations.Test;

import com.BDD_HRM.pages.Login_page;

public class login {

	@Test
	public static void loginPageLogin() throws InterruptedException {
	
		openBrowser("chrome");
		launchUrl("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		maxWindow();
		Thread.sleep(2000);
		Login_page log=new Login_page();
		log.verifyLogo();
		Thread.sleep(2000);
		log.enterUserName();
		Thread.sleep(2000);
		log.enterPassword();
		Thread.sleep(2000);
		log.loginButtonClick();
		Thread.sleep(2000);
		//closeBrowser();
	}
}
