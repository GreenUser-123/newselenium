package FWPageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class MyAccountPO {
	//CONSTRUCTORS
	WebDriver driver;
	
	public MyAccountPO(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}

	@FindBy(xpath = "//h2[text()='My Account']") // MyAccount Page heading
	WebElement msgHeading;
	
	@FindBy(xpath = "//div[@class='list-group']//a[text()='Logout']")
	WebElement lnkLogout;
	

	public boolean isMyAccountPageExists()   // MyAccount Page heading display status
	{
		try {
			return (msgHeading.isDisplayed());
		} catch (Exception e) {
			return (false);
		}
	}

	public void clickLogout() {
		lnkLogout.click();

	}
}
	
	
	
	
	/*WebDriver driver;
	public MyAccountPO(WebDriver driver){
		this.driver=driver;
	}
	
	//LOCATORS
	WebElement status =driver.findElement(By.xpath("//h2[normalize-space()='My Account']"));
	
	boolean var =status.isDisplayed();
    
	
   public boolean ispageexists() {
	   return(var);
	   
   }
}
	
	
	
	/*By myacc=By.xpath("//a[normalize-space()='My Account']");
	By accvisible=By.xpath("//h2[normalize-space()='My Account']");
	By orders=By.xpath("//h2[normalize-space()='My Orders']");
	By logout=By.xpath("//a[normalize-space()='Logout']");
	
	//ACTIONMETHODS
	public void Myaccoutclick() {
		driver.findElement(myacc).click();
	}
	public void myaccountvisible() {
		boolean status=driver.findElement(accvisible).isDisplayed();
		System.out.println("Account is displayed" + status);
	}
	public void Myordersvisible() {
		boolean status2=driver.findElement(orders).isDisplayed();
		System.out.println("Account is displayed" +status2);
	}
	public void Logoutclick() {
		driver.findElement(logout).click();
	}
*/

