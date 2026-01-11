package FWtestcases;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import FWPageObjects.HomepagePO;
import FWPageObjects.LoginPagePO;
import FWPageObjects.MyAccountPO;
import fwutilities.DataProviders;
import fwutilities.ExtentReportManager;

//@Listeners(fwutilities.ExtentReportManager.class)
public class TC_003_LoginDDT extends BaseClass{
	
   
    @Test(dataProvider="LoginData",dataProviderClass=DataProviders.class)
	public void verifydatadriver(String email,String pwd,String exp ) {
		
		
		HomepagePO hp=new HomepagePO(driver);
		hp.accountmethod();
		hp.login();
		
		LoginPagePO lp=new LoginPagePO(driver);
		lp.setloginmail(email);
		lp.setloginpass(pwd);
		lp.loginclick();
		
		//My Account Page
		MyAccountPO macc=new MyAccountPO(driver);
		boolean targetPage=macc.isMyAccountPageExists();
		
		if(exp.equalsIgnoreCase("Valid"))
		{
			if(targetPage==true)
			{
				driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
				macc.clickLogout();
				Assert.assertTrue(true);
			}
			else
			{
				Assert.assertTrue(false);
			}
		}
		
		if(exp.equalsIgnoreCase("Invalid"))
		{
			if(targetPage==true)
			{
				driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
				macc.clickLogout();
				Assert.assertTrue(false);
			}
			else
			{
				Assert.assertTrue(true);
			}
		}
    }
}
	
	

	

