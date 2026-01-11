package TestNGdemo;

import org.testng.annotations.Test;

public class NormalTestcase {
	
	@Test(priority=1)
	void openapp() {
		System.out.println("app opening");
	}
	
	@Test(priority=-1)
	void validlogo() {
		System.out.println("app is running");
	}
	
	@Test(priority=3)
	void logout() {
		System.out.println("close the app");
	}

}
