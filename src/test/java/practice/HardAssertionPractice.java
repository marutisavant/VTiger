package practice;

import org.testng.Assert;
import org.testng.annotations.Test;

public class HardAssertionPractice {
	@Test
	public void strictLevelHardAssertion() {
		String actualName = "robin";
		String epectedName = "robin";
		System.out.println("strict Level Hard Assertion started:");
//		Assert.assertEquals(actualName.equals(epectedName), true);
		/************************ or *****************/
		Assert.assertEquals(actualName,epectedName, "not validated" );
		/******************* or ************************/
//		Assert.assertTrue(actualName.equals(epectedName));	
		/******************* or ************************/
//		Assert.assertFalse(!actualName.equals(epectedName));		
		System.out.println("strict Level Hard Assertion end:");
	}
	
	@Test
	public void containsLevelHardAssertion() {
		String actualValue = "london";
		String expectedValue = "don";
		System.out.println("contains Level Hard Assertion started:");
//		Assert.assertEquals(actualValue.contains(expectedValue), true);
		/************************** or **********************/
		Assert.assertTrue(actualValue.contains(expectedValue));
		System.out.println("contains Level Hard Assertion ended:");
	}
}
