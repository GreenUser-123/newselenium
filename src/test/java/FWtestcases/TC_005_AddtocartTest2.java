package FWtestcases;

import java.time.Duration;

import org.testng.Assert;
import org.testng.annotations.Test;

import FWPageObjects.Addtocart2PO;
import FWPageObjects.AddtocartPO;
import fwutilities.DataProviders;

public class TC_005_AddtocartTest2 extends BaseClass {
	
	
	
@Test(priority=1,dataProvider="searchdata",dataProviderClass=DataProviders.class)	
public void TC5(String product){
		
		AddtocartPO AC=new AddtocartPO(driver);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		AC.productsearch(product);
		AC.buttonclick();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		AC.addtocartbtn();
		AC.addtocrtclick();
		
		String target=AC.ismessagedisplayed();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		System.out.println(target);
		Assert.assertTrue(target.contains("Success: You have added"));
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	    AC.shoppingcartclick();
	    
	    boolean confirm=AC.shopcartconfirm();
	    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	    Assert.assertEquals(confirm,true);
	    
	}

@Test(priority=2,dataProvider="searchdata2",dataProviderClass=DataProviders.class)
public void ADDCART2(String prd) {
	
	Addtocart2PO AC2=new Addtocart2PO(driver);
	
	AC2.searchmethod(prd);
	AC2.buttonclick();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	AC2.selectproduct();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	AC2.addtocartbutton();
	String msg=AC2.confirmtext();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	System.out.println(msg);
	Assert.assertTrue(msg.contains("Success: You have added"));
	
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	AC2.shoppingpage();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	boolean val=AC2.verifyprod();
	Assert.assertEquals(val, true);
}


}
