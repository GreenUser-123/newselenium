package pageobject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;

public class Loginpage2 {
	//PageFactory Approach
	WebDriver driver;
	
	//constructor
	Loginpage2(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
		
	}
	
	//locators //input[@placeholder='Username']
	
	@FindBy(how=How.XPATH, using="input[@placeholder='Username']")
	WebElement txt_usrname;	
	@FindBy(xpath="//input[@placeholder='Password']")
	WebElement pass;
	@FindBy(xpath="//button[normalize-space()='Login']")
	WebElement login;
	
	//action methods
	public void setusername(String name) {
		txt_usrname.sendKeys(name);
	}
	public void password(String pwd) {
		pass.sendKeys(pwd);
	}
	public void clickpage() {
		login.click();
	}
	

}
