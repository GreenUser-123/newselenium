package FWtestcases;
import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import FWPageObjects.AccRegisterPO;
import FWPageObjects.HomepagePO;

public class TC_001_AccounttRegistrationTest extends BaseClass{
	

	@Test
	public void TC1() {
		HomepagePO HP=new HomepagePO(driver);
		HP.accountmethod();
		HP.register();
	
		AccRegisterPO acc=new AccRegisterPO(driver);
		acc.firstnamemethod(randomeString().toUpperCase());
		acc.lastnamemethod(randomeString().toUpperCase());
		acc.emailmethod(randomeString() +"@gmail.com");
		acc.phone(randomeNumber());
		
		String setting=randomAlphaNumeric();
		acc.passwordmethod(setting);
		acc.password1method(setting);
		acc.clickmethod();
	}
		


		//WebElement msg1=acc.Messagemethod();
		//Assert.assertEquals(msg1, "Your Account Has Been Created!");
	

}
