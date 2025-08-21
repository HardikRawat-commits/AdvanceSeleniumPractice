package PracticeDay8_TestNG;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class Enabled {

	@Test(enabled = false)
	public void thisTestWillNotRun() {
		Reporter.log("This will not be printed");
	}
	
	@Test
	public void thisTestWillRun() {
		Reporter.log("This will printed");
	}
	
}
