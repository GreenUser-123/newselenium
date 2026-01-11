package TestNGdemo;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class AnnotationDemo2 {

	@BeforeClass
	void login(){
		System.out.println("This is login");
	}
	
	@Test
	void search() {
		System.out.println("This is search");
	}
	
	@Test
	void advancesearch() {
		System.out.println("This is search");
	}
	
	@AfterClass
	void logout() {
		System.out.println("This is Logout");
	}
	
}
