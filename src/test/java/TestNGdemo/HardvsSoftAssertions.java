package TestNGdemo;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.Assertion;
import org.testng.asserts.SoftAssert;

public class HardvsSoftAssertions {
	
	@Test
	void hard() {
		
		System.out.println("Statement1");
		System.out.println("Statement2");
		
		Assert.assertEquals(1,2); //hard assertion
		
		System.out.println("Statement1");
		System.out.println("Statement1");
		
	}
	@Test
	void soft() {
		System.out.println("Statement1");
		System.out.println("Statement2");
		
		SoftAssert sa=new SoftAssert();
		sa.assertEquals(1,2);
		
		System.out.println("Statement1");
		
		sa.assertAll();
		
		//Note: soft assertion will continue to execute even if the validation point fails 
		//Note:Hard assertions will not continue to execute if the validation point fails 
		
	}

	
	
}
