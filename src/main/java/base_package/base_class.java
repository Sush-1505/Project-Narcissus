package base_package;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.testng.annotations.AfterMethod;

public class base_class {

	public static RemoteWebDriver driver;
	
	public static void openBrowser(String browsername) {
		
		if(browsername.equalsIgnoreCase("chrome")) {
			driver=new ChromeDriver();
			System.out.println("Driver is opened");
		}
		else if(browsername.equalsIgnoreCase("firefox")) {
			driver=new FirefoxDriver();
			System.out.println("Driver is opened");
		}
		else if(browsername.equalsIgnoreCase("Safari")) {
			driver=new SafariDriver();
			System.out.println("Driver is opened");
		}
		else {
			throw new Error("Invalid Browser Name "+browsername);
		}
		
	}
	
	public static void launchUrl(String url) {
		driver.get(url);
	}
	
	public static WebElement getElement(String locatorType,String locatorPath) {
		WebElement element;
		if(locatorType.equalsIgnoreCase("xpath")) {
			element=driver.findElement(By.xpath(locatorPath));
		}
		else if(locatorType.equalsIgnoreCase("css")) {
			element=driver.findElement(By.cssSelector(locatorPath));
		}
		else if(locatorType.equalsIgnoreCase("id")) {
		element=driver.findElement(By.id(locatorPath));	
	}
	else {
		throw new Error("Invalid Locator Type "+locatorType);
	}
		return element;
}
	
	public static void enterText(String locatorType,String locatorPath,String text) {
		
	getElement(locatorType, locatorPath).sendKeys(text);
		
	}
	
	public static void clickOnElement(String locatorType,String locatorPath) {
		
		getElement(locatorType, locatorPath).click();
		
	}
	
	
	public static void closeBrowser() {
		driver.quit();
	}
	
	public static void maxWindow() {
		driver.manage().window().maximize();
	}
	
	public static void clickOnElement(String locator) {
		
		String locatorType=locator.split("##")[0];
		String locatorPath=locator.split("##")[1];
		clickOnElement(locatorType,locatorPath);
		
	}
	
	public static void clickOnElement(WebElement element) {
		
		element.click();
	}
	
	public static void enterText(String locator,String text) {
		
		String locatorType=locator.split("##")[0];
		String locatorPath=locator.split("##")[1];
		enterText(locatorType,locatorPath,text);
		
	}
	
	public static void enterText(WebElement element,String text) {
		element.sendKeys(text);
	}
	
	public static String getMassage(String locator) {
		
		String locatorType=locator.split("##")[0];
		String locatorPath=locator.split("##")[1];
       return getMassage(locatorType,locatorPath);
		
	}
	
	public static String getMassage(String locatorType,String locatorPath) {
	
		return getElement(locatorType, locatorPath).getText();
		
		
	}
}
