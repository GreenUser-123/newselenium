package TestNGDependency;

import org.testng.annotations.Test;

public class PaymentTests {
	
	@Test(priority=1, groups= {"sanity","regression","functional"})
	void paymentinrupees() {
		System.out.println("Payment in rupees");
	}
	
	@Test(priority=1 , groups= {"sanity","regression","functional"})
	void paymentindollar() {
		System.out.println("Payment in dollars");
	}
	@Test(priority=1, groups= {"sanity","regression","functional"})
	void paymentineuros() {
		System.out.println("Payment in euros");
	}

}
