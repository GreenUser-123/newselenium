package seleniumintro;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.WebDriver;

/*
Test case
---------
1) Launch browser (chrome)
2) Open URL https://demo.opencart.com/
3) Validate title should be "Your Store"
4) Close browser
*/

public class FirstTestcase {

	public static void main(String[] args) {
		
/*	//	1)Launch browser (chrome)
		//ChromeDriver driver=new ChromeDriver();
		WebDriver driver=new ChromeDriver();
	//	2)Open URL https://demo.opencart.com/
		driver.get("https://www.flipkart.com/");
	//  3)Validate Title of webpage
		String act_title=driver.getTitle();
		System.out.println(act_title);
		if(act_title.equals("Mobile Phones Online at Best Prices in India")) 
		{
			System.out.println("Test passed");
		}else {
			System.out.println("Test Failed");
		}
		
	//	4)Close browser
		driver.close();
	//	driver.quit();
	*/
		WebDriver driver=new ChromeDriver();
		driver.get("https://demo.nopcommerce.com/");
		String tit=driver.getTitle();
		System.out.println(tit);
		if(tit.equals("nopCommerce demo store. Home page title")) {
			System.out.println("Test Passed");
		}else {
			System.out.println("Test Failed");
		}
		driver.close();
	}

}
