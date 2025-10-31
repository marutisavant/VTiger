package testCaseRepo;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import genericUtility.BaseClass;
import objectRepo.CreateNewOrganizationPage;
import objectRepo.HomePage;
import objectRepo.OrganizationPage;

@Listeners(genericUtility.ListenersImplementaion.class)
public class TC_006 extends BaseClass {
	@Test(groups = {"regression"})
	public void ORG_003() throws Throwable {
		System.out.println("TC_006");
		HomePage hPage = new HomePage(driver);
		hPage.clickOnOrganizationMenu();
		OrganizationPage orgPage = new OrganizationPage(driver);
		orgPage.clickOnOrganizationIcon(driver);
		String orgName = eUtility.getStringDataFromExcelFile("Organizations", 7, 1);
		String email = eUtility.getStringDataFromExcelFile("Organizations", 7, 2);
		String industry = eUtility.getStringDataFromExcelFile("Organizations", 7, 3);
		String ownership = eUtility.getStringDataFromExcelFile("Organizations", 7, 4);
		String billingCity = eUtility.getStringDataFromExcelFile("Organizations", 7, 5);
		String billingState = eUtility.getStringDataFromExcelFile("Organizations", 7, 6);
		String billingCountry = eUtility.getStringDataFromExcelFile("Organizations", 7, 7);
		int random = jUtility.generateRandom(1000);
		CreateNewOrganizationPage createORG = new CreateNewOrganizationPage(driver);
		createORG.createNewOrganization(orgName+random, email, industry, ownership, billingCity, billingState, billingCountry);		
	}
}
