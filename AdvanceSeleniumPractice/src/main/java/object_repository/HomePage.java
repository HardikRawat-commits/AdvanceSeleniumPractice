package object_repository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {

	public HomePage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(linkText = "Organizations")
	private WebElement OrganizationsLink;
	
	@FindBy(linkText = "Calendar")
	private WebElement CalendarLink;
	
	@FindBy(linkText = "Contacts")
	private WebElement ContactsLink;
	
	@FindBy(linkText = "Opportunities")
	private WebElement OpportunitiesLink;
	
	@FindBy(linkText = "Products")
	private WebElement ProductsLink;
	
	@FindBy(linkText = "Documents")
	private WebElement DocumentsLink;
	
	@FindBy(linkText = "Leads")
	private WebElement LeadsLink;
	
	@FindBy(linkText = "Email")
	private WebElement EmailLink;
	
	@FindBy(linkText = "Trouble Tickets")
	private WebElement TroubleTicketsLink;
	
	@FindBy(linkText = "Dashboard")
	private WebElement DashboardLink;

	public WebElement getOrganizationsLink() {
		return OrganizationsLink;
	}

	public WebElement getCalendarLink() {
		return CalendarLink;
	}

	public WebElement getContactsLink() {
		return ContactsLink;
	}

	public WebElement getOpportunitiesLink() {
		return OpportunitiesLink;
	}

	public WebElement getProductsLink() {
		return ProductsLink;
	}

	public WebElement getDocumentsLink() {
		return DocumentsLink;
	}

	public WebElement getLeadsLink() {
		return LeadsLink;
	}

	public WebElement getEmailLink() {
		return EmailLink;
	}

	public WebElement getTroubleTicketsLink() {
		return TroubleTicketsLink;
	}

	public WebElement getDashboardLink() {
		return DashboardLink;
	}
	
	
}
