package genericUtility;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;


import io.github.bonigarcia.wdm.WebDriverManager;
import objectRepo.HomePage;
import objectRepo.LoginPage;

public class BaseClass {
	public WebDriver driver;
	public static WebDriver sDriver;
	public SeleniumUtility sUtility = new SeleniumUtility();
	public PropertiesUtility pUtility = new PropertiesUtility();
	public ExcelUtility eUtility = new ExcelUtility();
	public JavaUtility jUtility = new JavaUtility();
	
	@BeforeSuite(alwaysRun = true)
	public void createDBConnection() {
		System.out.println("database connection created");
	}
	
	@Parameters("browser")
	@BeforeClass(alwaysRun = true)
	public void launchBrowser(@Optional("chrome") String BROWSER) throws Throwable {
		if(BROWSER.equals("chrome")) {
			 driver = new ChromeDriver();
		}
		else if(BROWSER.equals("edge")) {
			WebDriverManager.chromedriver().setup();
			driver = new EdgeDriver();
		}
		else if(BROWSER.equals("firefox")) {
			driver = new FirefoxDriver();
		}
		
		else
			driver = new ChromeDriver();
		sDriver=driver;
		sUtility.maximizeWindow(driver);
		sUtility.impliciWait(driver, 10);
		String URL = pUtility.getDataFromPropertiesFile("url");
		sUtility.accessToApplication(driver, URL);
		System.out.println("Browser launch successfully");
	}
	
	@BeforeMethod(alwaysRun = true)
	public void loginBrowser() throws Throwable {
		String UN = pUtility.getDataFromPropertiesFile("un");
		String PWD = pUtility.getDataFromPropertiesFile("pwd");
		LoginPage lPage = new LoginPage(driver);
		lPage.loginToApplocation(UN, PWD);
		System.out.println("login done successfully");
	}
	
	@AfterMethod(alwaysRun = true)
	public void logoutOperation() {
		HomePage hPage = new HomePage(driver);
		hPage.logoutOperation(driver);
		System.out.println("logoout done successfully");
	}
	
	@AfterClass(alwaysRun = true)
	public void closeBrowser() {
		driver.quit();
		System.out.println("browser closed successfully");
	}
	
	@AfterSuite(alwaysRun = true)
	public void closeDBConnection() {
		System.out.println("db connection closed successfully");
	}
}
