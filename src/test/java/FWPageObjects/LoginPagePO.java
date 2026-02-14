 package FWPageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPagePO {
	
	WebDriver driver;
	//CONSTRUCTORS
	public LoginPagePO(WebDriver driver){
		this.driver=driver;
	}
	
	//LOCATORS
	By lmail=By.xpath("//input[@id='input-email']");
	By lpass=By.xpath("//input[@id='input-password']");
	By lclick=By.xpath("//input[@value='Login']");
	
	//ACTIONMETHODS
	public void setloginmail(String loname) {
		driver.findElement(lmail).sendKeys(loname);
	}
	public void setloginpass(String Lopass) {
		driver.findElement(lpass).sendKeys(Lopass);
	} 
	public void loginclick() {
		driver.findElement(lclick).click();
	}
	

}
