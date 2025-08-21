package PracticeDay1;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

public class WriteDataIntoProperties {
	public static void main(String[] args) throws IOException {
		
		//write data into properties file
		FileInputStream fis=new FileInputStream("C:\\Users\\hp\\eclipse-workspace\\AdvanceSeleniumPractice\\src\\test\\resources\\FileUtility\\CommonData.properties");
		Properties pObj=new Properties();
		pObj.load(fis);
		pObj.setProperty("orgName", "Tejasya Technologies");
		
		//Save
		FileOutputStream fos=new FileOutputStream("C:\\Users\\hp\\eclipse-workspace\\AdvanceSeleniumPractice\\src\\test\\resources\\CommonData.properties");
		pObj.store(fos, "Added orgName to properties file");
		fos.close();
		
        System.out.println("✅ orgName saved to CommonData.properties successfully.");

	}
}
