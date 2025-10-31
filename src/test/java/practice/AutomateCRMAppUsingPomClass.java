package practice;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import genericUtility.ExcelUtility;
import genericUtility.PropertiesUtility;
import genericUtility.SeleniumUtility;
import objectRepo.CreateNewLeadPage;
import objectRepo.CreateNewOrganizationPage;
import objectRepo.HomePage;
import objectRepo.LeadsPage;
import objectRepo.LoginPage;
import objectRepo.OrganizationPage;

public class AutomateCRMAppUsingPomClass {

	public static void main(String[] args) throws Throwable {
		WebDriver driver = new ChromeDriver();
		SeleniumUtility sUtility = new SeleniumUtility();
		sUtility.maximizeWindow(driver);
		sUtility.impliciWait(driver, 10);
		PropertiesUtility pUtility = new PropertiesUtility();
		LoginPage loginPage = new LoginPage(driver);
		sUtility.accessToApplication(driver, pUtility.getDataFromPropertiesFile("url"));
		loginPage.loginToApplocation(pUtility.getDataFromPropertiesFile("un"), pUtility.getDataFromPropertiesFile("pwd"));
		HomePage homePage = new HomePage(driver);
		homePage.clickOnLeadsMenu();
		LeadsPage leadsPage = new LeadsPage(driver);
		leadsPage.clickOnCreateLeadIcon();
		CreateNewLeadPage createLeadPage = new CreateNewLeadPage(driver);
		ExcelUtility excelUtility = new ExcelUtility();
		String firstName = excelUtility.getStringDataFromExcelFile("Leads", 1, 1);
		String lastName = excelUtility.getStringDataFromExcelFile("Leads", 1, 2);
		String company = excelUtility.getStringDataFromExcelFile("Leads", 1, 3);
		String leadSource = excelUtility.getStringDataFromExcelFile("Leads", 4, 3);
		String noOfEmployees = excelUtility.getStringDataFromExcelFile("Leads", 4, 4);
		String mobile = excelUtility.getStringDataFromExcelFile("Leads", 4, 5);
		String title = excelUtility.getStringDataFromExcelFile("Leads", 7, 3);
		String email = excelUtility.getStringDataFromExcelFile("Leads", 7, 4);
		String city = excelUtility.getStringDataFromExcelFile("Leads", 7, 5);
		String state = excelUtility.getStringDataFromExcelFile("Leads", 7, 6);
		String country = excelUtility.getStringDataFromExcelFile("Leads", 7, 7);
		
		createLeadPage.createNewLead(firstName, lastName, company);
//		createLeadPage.createNewLead(lastName, company, leadSource, noOfEmployees, mobile);
//		createLeadPage.createNewLead(lastName, company, title, email, city, state, country);
		
		homePage.clickOnOrganizationMenu();
		
		String orgName = excelUtility.getStringDataFromExcelFile("Organizations", 1, 1);
		String website = excelUtility.getStringDataFromExcelFile("Organizations", 1, 2);
		String phoneNo = excelUtility.getStringDataFromExcelFile("Organizations", 1, 3);
		String orgEmail = excelUtility.getStringDataFromExcelFile("Organizations", 4, 2);
		String industry = excelUtility.getStringDataFromExcelFile("Organizations", 4, 3);
		String ownership = excelUtility.getStringDataFromExcelFile("Organizations", 4, 4);
		String billingCity = excelUtility.getStringDataFromExcelFile("Organizations", 7, 5);
		String billingState = excelUtility.getStringDataFromExcelFile("Organizations", 7, 6);
		String billingCountry = excelUtility.getStringDataFromExcelFile("Organizations", 7, 7);
		OrganizationPage oPage = new OrganizationPage(driver);
		oPage.clickOnOrganizationIcon(driver);
		CreateNewOrganizationPage createOrgPage = new CreateNewOrganizationPage(driver);
		
		
//		createOrgPage.createNewOrganization(orgName, website, phoneNo);
//		createOrgPage.createNewOrganization(orgName, orgEmail, industry, ownership);
		createOrgPage.createNewOrganization(orgName, orgEmail, industry, ownership, billingCity, billingState, billingCountry);
		
		homePage.logoutOperation(driver);
		sUtility.closeBrowser(driver);
		
		
		
	}
}
