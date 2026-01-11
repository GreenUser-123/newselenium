package FWtestcases;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import FWPageObjects.HomepagePO;
import FWPageObjects.LoginPagePO;
import FWPageObjects.MyAccountPO;

//@Listeners(fwutilities.ExtentReportManager.class)
public class TC_002_LoginPageTest extends BaseClass{
	
	@Test
	public void LoginTest() {
		
		HomepagePO hp=new HomepagePO(driver);
		hp.accountmethod();
		hp.login();
		
		LoginPagePO lp=new LoginPagePO(driver);
		lp.setloginmail("universe1111@gmail.com");
		lp.setloginpass("universe1111");
		lp.loginclick();
		
		MyAccountPO AP=new MyAccountPO(driver);
		boolean targetpage=AP.isMyAccountPageExists();
		Assert.assertEquals(targetpage, true,"LoginPassed");
		AP.clickLogout();
		
	/*	boolean targetpage=AP.ismyaccounpageexists();
		Assert.assertEquals(targetpage,true);
		AP.Myaccoutclick();
		AP.myaccountvisible();
		AP.Myordersvisible();
		AP.Logoutclick();
		*/
	}

}
