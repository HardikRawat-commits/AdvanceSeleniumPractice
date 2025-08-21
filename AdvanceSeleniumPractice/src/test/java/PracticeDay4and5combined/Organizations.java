package PracticeDay4and5combined;

import java.io.IOException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import PracticeDay3_GenericUtility.FileUtility;
import PracticeDay3_GenericUtility.WebDriverUtility;
import object_repository.HomePage;
import object_repository.LoginPage;
import object_repository.OrganizationsPage;

public class Organizations {

	public static void main(String[] args) throws IOException {
		
        // 1. Access FileUtility
		FileUtility fileUtil=new FileUtility();
		
        // 2. Read each value using key, and store into variables
		String URL=fileUtil.getDataFromPropertiesFile("url");
		String UN=fileUtil.getDataFromPropertiesFile("username");
		String PWD=fileUtil.getDataFromPropertiesFile("password");
		String BROWSER=fileUtil.getDataFromPropertiesFile("browser");
			
		WebDriver driver=null;
		
		switch (BROWSER) {
		case "chrome":
			driver=new ChromeDriver();
			break;
		case "firefox":
			driver=new FirefoxDriver();
			break;
		case "edge":
			driver=new EdgeDriver();
			break;
		default:
			driver=new ChromeDriver();
			break;
		}
		
		//Access web-driver utility
		WebDriverUtility wdUtil=new WebDriverUtility(driver);
		//Maximize the window
		wdUtil.maximizeWindow();
		//Wait for page to load
		wdUtil.waitForPageLoad();
		
		driver.get(URL);
		
		//Now we have to login to the V-Tiger
		//Access the login page
		LoginPage lp=new LoginPage(driver);
		lp.getUsername().sendKeys(UN);
		lp.getPassword().sendKeys(PWD);
		lp.getLoginButton().click();
		
		//Now, Access the home page
		HomePage hp=new HomePage(driver);
		hp.getOrganizationsLink().click();
		
		//Now,Access the Organizations page
		OrganizationsPage op=new OrganizationsPage(driver);
		op.getAddOrganizations().click();
		op.getOrgName().sendKeys("Tejasya Technologies");
		op.getWebsiteName().sendKeys("www.tejasteck.co.in");
		op.getTickerSymbol().sendKeys("TEJ-001");
		op.getSave().click();
		
		//Hover on Profile Icon
//		wdUtil.hover(op.getProfileIcon());
		
		Actions act=new Actions(driver);
		WebElement ProfileIcon=op.getProfileIcon();
		act.moveToElement(ProfileIcon).build().perform();

		op.getSignOut().click();
		
		wdUtil.DeadWait(4000);
		wdUtil.closeBrowser();		
	}	
}