package FWPageObjects;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AddtocartPO {
	//CONSTRUCTORS
	WebDriver driver ;
	
	public AddtocartPO(WebDriver driver){
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	//LOCATORS
	@FindBy(xpath="//input[@type='text']")
	WebElement searchbox;
	
	@FindBy(xpath="//button[@class='btn btn-default btn-lg']")
	WebElement srchbtn;
	
	@FindBy(xpath="//img[@class='img-responsive']")
	WebElement Cart;
	
	@FindBy(xpath="//button[@id='button-cart']")
	WebElement cartclick;
	
	@FindBy(xpath= "//div[@class='alert alert-success alert-dismissible' and contains(text(),'Success: You have added')]")
	 WebElement msgheading;
	 
	 @FindBy(xpath="//a[normalize-space()='shopping cart']")
	 WebElement shoppingcartpage;
	 
	 @FindBy(xpath="//td[normalize-space()='Product 14']")
	 WebElement Shoppingcartverification;
	
	//Action methods
	
	public void productsearch(String pname) {
		searchbox.sendKeys(pname);
	}
	
	public void buttonclick() {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		srchbtn.click();
	}
	
	public void addtocartbtn() {
		Cart.click();
	}
	
	public void addtocrtclick() {
		cartclick.click();
	}
	
	public String ismessagedisplayed() {
		
		return msgheading.getText();
	}
	
	public void shoppingcartclick() {
		
		shoppingcartpage.click();
		
	}
	
	public boolean shopcartconfirm() {
		return Shoppingcartverification.isDisplayed();
	}

}
