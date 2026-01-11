package TestNGdemo;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class HardAssertions {
	
	@Test
	void test() {
		
		//Assert.assertEquals("123","xyz");
		//Assert.assertEquals(123,123);
		
		Assert.assertNotEquals(123,"123");
		
		//SoftAssert sa=new SoftAssert();
		//sa.assertEquals(1,2);

	
	}

}
