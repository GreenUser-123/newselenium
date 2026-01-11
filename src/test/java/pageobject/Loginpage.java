package pageobject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Loginpage {
	
	WebDriver driver;
	
	//constructor
	Loginpage(WebDriver driver){
		this.driver=driver;
	}
	
	//locators

   By usrname=By.xpath("//input[@placeholder='Username']");
   By pwd=By.xpath("//input[@placeholder='Password']");
   By login=  By.xpath("//button[normalize-space()='Login']");
	
	//Action methods
   public void setusername(String user) {
	   driver.findElement(usrname).sendKeys(user);
   }
   
   public void password(String pass) {
	   driver.findElement(usrname).sendKeys(pass);
   }
   
   public void clickpage() {
	   driver.findElement(login).click();
   }
   
   

}
