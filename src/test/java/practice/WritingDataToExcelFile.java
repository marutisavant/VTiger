package practice;

import genericUtility.ExcelUtility;

public class WritingDataToExcelFile {

	public static void main(String[] args) throws Throwable {
		ExcelUtility eUtility = new ExcelUtility();
		eUtility.writeDataToExcel("Animal", 4, 2, "horse");
		eUtility.writeDataToExcel("Human", 4, 2, "siddarth");
	}
}
