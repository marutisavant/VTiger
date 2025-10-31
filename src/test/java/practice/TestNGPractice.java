package practice;

import org.testng.annotations.Test;

public class TestNGPractice {
	@Test(priority = 1)
	public void display() {
		System.out.println("hi");
	}
	
	@Test(priority = 0)
	public void display2() {
		System.out.println("hello2");
	}
	
	@Test
	public void display3() {
		System.out.println("hello3");
	}
}
