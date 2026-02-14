package FWtestcases;

import java.time.Duration;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import FWPageObjects.AddtocartPO;
import fwutilities.DataProviders;

public class TC_004_AddtocartTest extends BaseClass{
	
	@Test(dataProvider="searchdata",dataProviderClass=DataProviders.class)
	public void TC4(String product){
		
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
		Assert.assertTrue(target.contains("Success: You have added iMac"));
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	    AC.shoppingcartclick();
	    
	    boolean confirm=AC.shopcartconfirm();
	    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	    Assert.assertEquals(confirm,true);
	}

}
