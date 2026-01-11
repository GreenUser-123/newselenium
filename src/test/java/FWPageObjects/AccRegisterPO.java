package FWPageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class AccRegisterPO {
	
	WebDriver driver;

	//CONSTRUCTOR
	public AccRegisterPO(WebDriver driver){
		this.driver=driver;
	}
	
	//LOCATORS

By firstname=By.xpath("//input[@id='input-firstname']");
By lastname=By.xpath("//input[@id='input-lastname']");
By email=By.xpath("//input[@id='input-email']");
By phone=By.xpath("//input[@id='input-telephone']");
By password=By.xpath("//input[@id='input-password']");
By password1=By.xpath("//input[@id='input-confirm']");
By clicknext=By.xpath("//input[@value='Continue']");
//By confirmationmsg=By.xpath("//h1[normalize-space()='Your Account Has Been Created!']");

	
	//ACTIONMETHODS
 public void firstnamemethod(String fname) {
	 driver.findElement(firstname).sendKeys(fname);
 }
 public void lastnamemethod(String lname) {
	 driver.findElement(lastname).sendKeys(lname);
 }
 public void emailmethod(String ename) {
	 driver.findElement(email).sendKeys(ename);
 }
 public void phone(String phno) {
	 driver.findElement(phone).sendKeys(phno);
 }
 public void passwordmethod(String pass) {
	 driver.findElement(password).sendKeys(pass);
 }
 public void password1method(String pass1) {
	 driver.findElement(password1).sendKeys(pass1);
 }
 public void clickmethod() {
	 driver.findElement(clicknext).click();
 }
/* public WebElement Messagemethod() {
	 WebElement msg=driver.findElement(confirmationmsg);
	return msg; 
 }*/
}
