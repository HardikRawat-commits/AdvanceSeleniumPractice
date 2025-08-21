package PracticeDay8_TestNG;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class ThreadPoolSize {

	@Test(invocationCount = 3,threadPoolSize = 2)
	public void openSite() {
		WebDriver driver=new ChromeDriver();
		Reporter.log("Ram Ram",true);	
		driver.quit();
	}	
}