package practice;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.List;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelUtility2 {
	public List<String> fetchAndWriteDataFromExcelFile(String sheetName, int rows, List<String> a1) throws Throwable {
		FileInputStream fis = new FileInputStream("D:\\Maruti\\Selenium\\Selenium Files\\TestData1.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		Sheet sh1 = wb.createSheet(sheetName);
		DataFormatter df = new DataFormatter();
		List<String> a2 = new ArrayList<String>();
		for (int i = 1; i <= rows; i++) {
			Row r = sh1.createRow(i);
			for (int j = 0; j < a1.size(); j++) 
				r.createCell(j).setCellValue(a1.get(j));
		}
		FileOutputStream fos = new FileOutputStream("D:\\Maruti\\Selenium\\Selenium Files\\TestData1.xlsx");
		wb.write(fos);
		Sheet sh2 = wb.getSheet(sheetName);
		for(int i=0;i<=sh2.getLastRowNum();i++) {
			try {
			Row r2 = sh2.getRow(i);
			for(int j=0; j<=r2.getLastCellNum();j++) {
				Cell c = r2.getCell(j);
				String value = df.formatCellValue(c);
				a2.add(value);
				
			}
			}
			catch(Throwable e) {}
		}
		return a2;
	}

}
