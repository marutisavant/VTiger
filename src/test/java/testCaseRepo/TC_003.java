package testCaseRepo;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import genericUtility.BaseClass;
import objectRepo.CreateNewLeadPage;
import objectRepo.HomePage;
import objectRepo.LeadsPage;

@Listeners(genericUtility.ListenersImplementaion.class)
public class TC_003 extends BaseClass{
	@Test(groups = {"smoke"})
	public void LE_003() throws Throwable {
		System.out.println("TC_003");
		HomePage hPage = new HomePage(driver);
		LeadsPage lPage = new LeadsPage(driver);
		CreateNewLeadPage createLeadPage = new CreateNewLeadPage(driver);
		hPage.clickOnLeadsMenu();
		lPage.clickOnCreateLeadIcon();
		String lastName = eUtility.getStringDataFromExcelFile("Leads", 7, 1);
		String company = eUtility.getStringDataFromExcelFile("Leads", 7, 2);
		String title = eUtility.getStringDataFromExcelFile("Leads", 7, 3);
		String email = eUtility.getStringDataFromExcelFile("Leads", 7, 4);
		String city = eUtility.getStringDataFromExcelFile("Leads", 7, 5);
		String state = eUtility.getStringDataFromExcelFile("Leads", 7, 6);
		String country = eUtility.getStringDataFromExcelFile("Leads", 7, 7);
		createLeadPage.createNewLead(lastName, company, title, email, city, state, country);
	}

}
