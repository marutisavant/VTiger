package objectRepo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CreateNewLeadPage {
	@FindBy(xpath = "//input[@name='firstname']")
	private WebElement firstName;

	@FindBy(xpath = "//input[@name='lastname']")
	private WebElement lastName;

	@FindBy(xpath = "//input[@name='company']")
	private WebElement company;

	@FindBy(xpath = "//input[@id='designation']")
	private WebElement titleTF;

	@FindBy(xpath = "//select[@name='leadsource']")
	private WebElement leadSourceDropdown;

	@FindBy(xpath = "//input[@id='noofemployees']")
	private WebElement noOfEmployees;

	@FindBy(xpath = "//input[@id='mobile']")
	private WebElement mobileTF;

	@FindBy(xpath = "//input[@id='email']")
	private WebElement emailTF;

	@FindBy(xpath = "//input[@id='city']")
	private WebElement cityTF;

	@FindBy(xpath = "//input[@id='state']")
	private WebElement stateTF;

	@FindBy(xpath = "//input[@id='country']")
	private WebElement countryTF;

	@FindBy(xpath = "//input[@title='Save [Alt+S]']")
	private WebElement saveButton;

	public CreateNewLeadPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	public WebElement getFirstName() {
		return firstName;
	}

	public WebElement getLastName() {
		return lastName;
	}

	public WebElement getCompany() {
		return company;
	}

	public WebElement getTitleTF() {
		return titleTF;
	}

	public WebElement getLeadSourceDropdown() {
		return leadSourceDropdown;
	}

	public WebElement getNoOfEmployees() {
		return noOfEmployees;
	}

	public WebElement getMobileTF() {
		return mobileTF;
	}

	public WebElement getEmailTF() {
		return emailTF;
	}

	public WebElement getCityTF() {
		return cityTF;
	}

	public WebElement getStateTF() {
		return stateTF;
	}

	public WebElement getCountryTF() {
		return countryTF;
	}
	
	public WebElement getSaveButton() {
		return saveButton;
	}
	/**
	 * 
	 * @param firstName
	 * @param lastName
	 * @param company
	 */
	public void createNewLead(String firstName, String lastName, String company) {
		getFirstName().sendKeys(firstName);
		getLastName().sendKeys(lastName);
		getCompany().sendKeys(company);
		getSaveButton().click();
	}
	
	/**
	 * 
	 * @param lastName
	 * @param company
	 * @param title
	 * @param email
	 * @param city
	 * @param state
	 * @param country
	 */
	public void createNewLead(String lastName, String company, String title, String email, String city, String state, String country) {
		getLastName().sendKeys(lastName);
		getCompany().sendKeys(company);
		getEmailTF().sendKeys(email);
		getCityTF().sendKeys(city);
		getStateTF().sendKeys(state);
		getCountryTF().sendKeys(country);
		getSaveButton().click();
	}
	/**
	 * 
	 * @param lastName
	 * @param company
	 * @param leadSource
	 * @param noOfEmployees
	 * @param mobile
	 */
	public void createNewLead(String lastName, String company, String leadSource, String noOfEmployees, String mobile) {
		getLastName().sendKeys(lastName);
		getCompany().sendKeys(company);
		getLeadSourceDropdown().sendKeys(leadSource);
		getNoOfEmployees().sendKeys(noOfEmployees);
		getMobileTF().sendKeys(mobile);		
		getSaveButton().click();
	}

}
