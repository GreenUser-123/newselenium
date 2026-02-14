package FWPageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Addtocart2PO {
	
	//CONSTRUCTOR
	WebDriver driver;
	
	 public Addtocart2PO(WebDriver driver){
		 this.driver=driver;
		 PageFactory.initElements(driver, this);
	}
	 
		@FindBy(xpath="//input[@type='text']")
		WebElement searchbox;
		
		@FindBy(xpath="//button[@class='btn btn-default btn-lg']")
		WebElement srchbtn;
		
		@FindBy(xpath="//img[@title='MacBook Air']") 
		WebElement prodclick;
		
		@FindBy(xpath="//button[@id='button-cart']")
		WebElement cartclick;
		
		@FindBy(xpath= "//div[@class='alert alert-success alert-dismissible' and contains(text(),'Success: You have added')]")
		 WebElement msgheading;
		
		@FindBy(xpath="//a[normalize-space()='shopping cart']")
		 WebElement shoppingcartpage;
		
		@FindBy(xpath="//td[normalize-space()='Product 17']")
		 WebElement Shoppingcartverification;
		
		
		
		public void searchmethod(String prd) {
			 searchbox.sendKeys(prd);
		}
		
		public void buttonclick() {
			srchbtn.click();
		}
		
		public void selectproduct() {
			prodclick.click();
		}
		
		public void addtocartbutton() {
			cartclick.click();
		}
		public String confirmtext() {
			return msgheading.getText();	 
		}
		
		public void shoppingpage() {
			shoppingcartpage.click();
		}
		
		public boolean verifyprod() {
			return Shoppingcartverification.isDisplayed();
		}
		 

	 
	 

}
