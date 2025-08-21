package PracticeDay11_TestNG;

import org.testng.annotations.Test;

import Base_Utility.BaseClass;
import object_repository.HomePage;
import object_repository.OrganizationsPage;

public class Organizations extends BaseClass{

	@Test(invocationCount = 5)
	public void VTiger() throws InterruptedException{
		HomePage hp=new HomePage(sdriver);
		hp.getOrganizationsLink().click();
		
		OrganizationsPage op=new OrganizationsPage(sdriver);
		op.getAddOrganizations().click();
		op.getOrgName().sendKeys("PBH Technologies");
		op.getWebsiteName().sendKeys("www.pbhtechsolutions.com");
		op.getTickerSymbol().sendKeys("PBH-001");
		op.getSave().click();
	}
}