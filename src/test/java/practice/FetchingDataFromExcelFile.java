package practice;

import java.io.FileInputStream;
import java.util.List;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

import genericUtility.ExcelUtility;

public class FetchingDataFromExcelFile {

	public static void main(String[] args) throws Throwable {
//		FileInputStream fis = new FileInputStream("D:\\Maruti\\Selenium\\Selenium Files\\TestData1.xlsx");
//		Workbook wb = WorkbookFactory.create(fis);
//		Sheet sh = wb.getSheet("Animal");
//		Row r = sh.getRow(2);
//		Cell c = r.getCell(0);
//		String value = c.getStringCellValue();
//		System.out.println(value);		
//		
		//fetching single values
//		ExcelUtility eUtility = new ExcelUtility();
//		String value1 = eUtility.getStringDataFromExcelFile("Animal", 4, 1);
//		System.out.println(value1);
//		String value2 = eUtility.getStringDataFromExcelFile("Bird", 2, 1);
//		System.out.println(value2);
		
		//fetching multiple values
		ExcelUtility eUtility = new ExcelUtility();
		List<String> a1 = eUtility.getMultipleDataFromExcelFile("Animal", 1, 0);
		System.out.println(a1);
		
		
		
		
	}

}
