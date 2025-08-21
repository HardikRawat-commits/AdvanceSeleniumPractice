package object_repository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class OrganizationsPage {

	public OrganizationsPage(WebDriver driver) {
	PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath = "//img[@title=\"Create Organization...\"]")
	private WebElement addOrganizations;
	
	@FindBy(name = "accountname")
	private WebElement orgName;
	
	@FindBy(className = "detailedViewTextBox")
	private WebElement websiteName;
	
	@FindBy(name = "tickersymbol")
	private WebElement TickerSymbol;
	
	@FindBy(css = "input[title=\"Save [Alt+S]\"]")
	private WebElement Save;
	
	@FindBy(xpath = "//img[@src=\"themes/softed/images/user.PNG\"]")
	private WebElement profileIcon;
	
	@FindBy(linkText = "Sign Out")
	private WebElement SignOut;

	public WebElement getAddOrganizations() {
		return addOrganizations;
	}

	public WebElement getOrgName() {
		return orgName;
	}

	public WebElement getWebsiteName() {
		return websiteName;
	}

	public WebElement getTickerSymbol() {
		return TickerSymbol;
	}

	public WebElement getSave() {
		return Save;
	}

	public WebElement getProfileIcon() {
		return profileIcon;
	}

	public WebElement getSignOut() {
		return SignOut;
	}	
}