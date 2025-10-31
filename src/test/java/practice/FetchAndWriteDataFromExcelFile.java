package practice;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class FetchAndWriteDataFromExcelFile {

	public static void main(String[] args) throws Throwable {
		ExcelUtility2 eUtility = new ExcelUtility2();
		
		Scanner sc = new Scanner(System.in);
		System.out.println("enter sheetname:");
		String sheetName = sc.nextLine();
		System.out.println("enter row index:");
		int rowIndex = sc.nextInt();
		List<String> a1 = new ArrayList<String>();

		System.out.println("enter size of data to be entered into cells:");
		int size = sc.nextInt();
		for (int i = 1; i <= size; i++) {
			System.out.println("enter " + i + " data:");
			String data = sc.next();
			a1.add(data);
		}
		System.out.println(a1);
		
		ExcelUtility2 eu = new ExcelUtility2();
		List<String> a2 = eu.fetchAndWriteDataFromExcelFile(sheetName, rowIndex, a1);
		System.out.println(a2);

	}

}
