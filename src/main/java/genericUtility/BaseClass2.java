package genericUtility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import objectRepo.HomePage;
import objectRepo.LoginPage;

public class BaseClass2 {
	public WebDriver driver;
	public SeleniumUtility sUtility = new SeleniumUtility();
	public PropertiesUtility pUtility = new PropertiesUtility();
	public ExcelUtility eUtility = new ExcelUtility();
	public JavaUtility jUtility = new JavaUtility();

	@BeforeSuite(alwaysRun = true)
	public void createDBConnection() {
		System.out.println("database connection created");
	}

	@BeforeClass(alwaysRun = true)
	public void launchBrowser() throws Throwable {
		System.out.println("from before class");

	}

	@BeforeMethod(alwaysRun = true)
	public void loginBrowser() throws Throwable {
		driver = new ChromeDriver();
		sUtility.maximizeWindow(driver);
		sUtility.impliciWait(driver, 10);
		String URL = pUtility.getDataFromPropertiesFile("url");
		sUtility.accessToApplication(driver, URL);
		String UN = pUtility.getDataFromPropertiesFile("un");
		String PWD = pUtility.getDataFromPropertiesFile("pwd");
		LoginPage lPage = new LoginPage(driver);
		lPage.loginToApplocation(UN, PWD);
		System.out.println("Browser launch successfully");
		System.out.println("login done successfully");
	}

	@AfterMethod(alwaysRun = true)
	public void logoutOperation() {
		HomePage hPage = new HomePage(driver);
		hPage.logoutOperation(driver);
		System.out.println("logoout done successfully");
		driver.quit();
		System.out.println("browser closed successfully");
	}

	@AfterClass(alwaysRun = true)
	public void closeBrowser() {
		System.out.println("from after class");
		
	}

	@AfterSuite(alwaysRun = true)
	public void closeDBConnection() {
		System.out.println("db connection closed successfully");
	}
}
