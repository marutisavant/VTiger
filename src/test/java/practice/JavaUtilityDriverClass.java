package practice;

import genericUtility.JavaUtility;

public class JavaUtilityDriverClass {

	public static void main(String[] args) {
		JavaUtility jUtility = new JavaUtility();
		String cal = jUtility.getCalendarDetails("dd-MM-YYYY");
		int random = jUtility.generateRandom(2000);
		System.out.println(cal);
		System.out.println(random);
		
	}

}
