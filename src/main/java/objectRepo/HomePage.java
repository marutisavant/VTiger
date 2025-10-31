package objectRepo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import genericUtility.SeleniumUtility;

public class HomePage {
	
	@FindBy(xpath = "//td[@class='tabUnSelected']/a[text()='Leads']")
	private WebElement leadsMenu;
	
	@FindBy(xpath = "//td[@class='tabUnSelected']/a[text()='Organizations']")
	private WebElement organizationsMenu;
	
	@FindBy(xpath = "//img[@src='themes/softed/images/user.PNG']")
	private WebElement accountsIcon;
	
	@FindBy(xpath = "//a[text()='Sign Out']")
	private WebElement logoutOption;
	
	public HomePage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	public WebElement getLeadsMenu() {
		return leadsMenu;
	}

	public WebElement getOrganizationsMenu() {
		return organizationsMenu;
	}

	public WebElement getAccountsIcon() {
		return accountsIcon;
	}

	public WebElement getLogoutOption() {
		return logoutOption;
	}
	
	/**
	 * this is a business library to click on leads menu
	 */
	public void clickOnLeadsMenu() {
		getLeadsMenu().click();		
	}
	
	/**
	 * this is a business library to click on organization menu
	 */
	public void clickOnOrganizationMenu() {
		getOrganizationsMenu().click();
	}
	
	/**
	 * this is a business library to perform logout operation
	 * @param driver
	 */
	public void logoutOperation(WebDriver driver) {
		SeleniumUtility sU = new SeleniumUtility();
		sU.mouseHoveringAction(driver, accountsIcon);
		getLogoutOption().click();
		
	}
}
