package PracticeDay14_AdvanceTestReports;

import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class FB {
	
	@Test
	public void addReports() {
		ExtentSparkReporter spark=new ExtentSparkReporter(
				"C:\\Users\\hp\\eclipse-workspace\\AdvanceSeleniumPractice\\AdvanceReports\\Report1.html");
	
		spark.config().setDocumentTitle("First report generation");
		spark.config().setReportName("Start");
		spark.config().setTheme(Theme.DARK);
		
		ExtentReports report=new ExtentReports();
		report.setSystemInfo("Browser", "chrome");
		report.setSystemInfo("window", "11");
		report.setSystemInfo("IDE", "Eclipse");
		
		ExtentTest test=report.createTest("Method 1");
		test.log(Status.INFO, "This is Information");
		test.log(Status.SKIP, "This is skipping");
		test.log(Status.WARNING, "This is warning");
		test.log(Status.PASS, "This is passing");
		test.log(Status.FAIL, "This is failing");
		
		report.flush();
		
	}
	
}
