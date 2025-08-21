package PracticeDay6and7_TestNG;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class TestNGAnnotations {
	WebDriver driver;
	public static WebDriver sdriver;
	
	@BeforeSuite
	public void reportConfig() {
		System.out.println("DB connection + Report Configuration");
	}
	
	@BeforeTest
	public void preCondition(){
		System.out.println("Pre conditions");
	}
	
	@BeforeClass
	public void openBrowser() {
		System.out.println("Open the browser");		
	}
	
	@BeforeMethod
	public void login() {
		System.out.println("Login");
	}
	
	@Test
	public void vtiger() {
		System.out.println("run");
	}
	
	@AfterMethod
	public void logout() {
		System.out.println("Logout");
	}
	
	@AfterClass
	public void closeBrowser() {
		System.out.println("Close the browser");
			}
	
	@AfterTest
	public void postCondition() {
		System.out.println("Post conditions");
	}
	
	@AfterSuite
	public void reportBackup() {
		System.out.println("DB connection close + Report Backup");
	}
}