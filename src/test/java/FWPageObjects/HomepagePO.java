package FWPageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.WebDriver;

public class HomepagePO {

	//constructors
	WebDriver driver;
	
	
	public HomepagePO(WebDriver driver) {
		this.driver=driver;
	}
	//Locators
	By account=By.xpath("//a[@title='My Account']");
	By register=By.xpath("//a[normalize-space()='Register']");
	By login=By.xpath("//a[normalize-space()='Login']");
	
	//Actions methods
	
	public void accountmethod() {
		driver.findElement(account).click();
	}
	
	public void register() {
		driver.findElement(register).click(); 
	}
	public void login() {
		driver.findElement(login).click();
	}
}
