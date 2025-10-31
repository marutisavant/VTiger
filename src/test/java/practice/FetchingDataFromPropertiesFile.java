package practice;
import java.io.FileInputStream;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import genericUtility.PropertiesUtility;
public class FetchingDataFromPropertiesFile {

	public static void main(String[] args) throws Throwable {
		/*
		 * hardcoding from script
		 */
		
//		FileInputStream fis = new FileInputStream("D:\\Maruti\\Selenium\\Selenium Files\\TestData1.properties");
//		Properties prop = new Properties();
//		prop.load(fis);
//		String value = prop.getProperty("url");
//		System.out.println(value);
		/*
		 * passing from user 
		 */
		
		PropertiesUtility pUtility = new PropertiesUtility();
//		WebDriver driver = new ChromeDriver();
		String value = pUtility.getDataFromPropertiesFile("url");
//		driver.get(value);
		System.out.println(value);
	}

}
