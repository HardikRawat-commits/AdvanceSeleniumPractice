package PracticeDay8_TestNG;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class Priority {
	@Test(priority  = 2)
	public void stepTwo(){
		Reporter.log("Step 2 - Priority 2");
	}
	
	@Test(priority = 1)
		public void stepOne() {
		Reporter.log("Step 1 - Priority 1");
		}
	
	@Test(priority = 3)
	public void stepThree() {
		Reporter.log("Step 3 - Priority 3");
	}
	
}