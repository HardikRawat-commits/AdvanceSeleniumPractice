package PracticeDay1;


import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Organizations {
	
	public static void main(String[] args) throws FileNotFoundException,IOException, InterruptedException {
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		driver.get("http://localhost:8888/index.php?action=Login&module=Users");
		
		//Login to V-tiger
		//(1)Locate the user name and fill it 
		WebElement UN=driver.findElement(By.name("user_name"));
		UN.sendKeys("admin");
		
		//(2)Locate the password and fill it
		WebElement PWD=driver.findElement(By.name("user_password"));
		PWD.sendKeys("password");
		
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
