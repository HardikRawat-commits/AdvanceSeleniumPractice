package PracticeDay1;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;

public class FetchDataFromProperties {
	
	public static void main(String[] args) throws FileNotFoundException,IOException, InterruptedException {
		
		//Fetch the data from properties file
		
		//Step 1: Get the java representation object of the physical file
		FileInputStream fis=new FileInputStream("C:\\Users\\hp\\eclipse-workspace\\AdvanceSeleniumPractice\\src\\test\\resources\\FileUtility\\CommonData.properties");
		
		//Step 2:By using the object of properties class, call load() and load all keys
		Properties pObj=new Properties();
		pObj.load(fis);
		
		//Step 3:By using getProperty(),fetch the value
		String BROWSER=pObj.getProperty("browser");
		String URL=pObj.getProperty("url");
		String USERNAME=pObj.getProperty("username");
		String PASSWORD=pObj.getProperty("password");
	
		//Initialize the interface with the help of reference variable "driver"
		WebDriver driver=null;
		
		switch (BROWSER) {
		case "chrome" :
			driver = new ChromeDriver();
			break;
		case "edge" :
			driver = new EdgeDriver();
			break;
		case "firefox" :
			driver = new FirefoxDriver();
			break;
		default:
			driver=new ChromeDriver();
			break;
		}
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		driver.get(URL);
		
		//Login to V-tiger
		//(1)Locate the user name and fill it 
		WebElement UN=driver.findElement(By.name("user_name"));
		UN.sendKeys(USERNAME);
		
		//(2)Locate the password and fill it
		WebElement PWD=driver.findElement(By.name("user_password"));
		PWD.sendKeys(PASSWORD);
		
		driver.findElement(By.id("submitButton")).click();
		
		//Click the Organizations
		driver.findElement(By.linkText("Organizations")).click();
		
		//Click the [+] sign
		driver.findElement(By.xpath("//img[@title=\"Create Organization...\"]")).click();
//		driver.findElement(By.cssSelector("img[title=\"Create Organization...\"]")).click();
		
		//Fill the Organization Information
		driver.findElement(By.name("accountname")).sendKeys("Tejasya Technologies");
		driver.findElement(By.className("detailedViewTextBox")).sendKeys("tejasyatechnologies.co.in");
		driver.findElement(By.name("tickersymbol")).sendKeys("TEJ-001");
		
		//Save the details
		driver.findElement(By.cssSelector("input[title=\"Save [Alt+S]\"]")).click();

		//Logout
		WebElement ProfileIcon = driver.findElement(By.cssSelector("img[src='themes/softed/images/user.PNG']"));
		 Actions act=new Actions(driver);
		 act.moveToElement(ProfileIcon).perform();
		
		 driver.findElement(By.linkText("Sign Out")).click();
		 
		 Thread.sleep(4000);
		 driver.close();
		 
	}
	
}
