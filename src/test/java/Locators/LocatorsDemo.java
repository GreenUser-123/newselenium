package Locators;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class LocatorsDemo {

	public static void main(String[] args) {
		
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://demoblaze.com/");
	//	WebElement SB=driver.findElement(By.name("q"));
		//SB.sendKeys("macbook");

    //  driver.findElement(By.name("search")).sendkeys("macbook");
		//driver.findElement(By.linkText("Mobiles")).click();
	    
	//	WebElement logo=driver.findElement(By.id("a-page"));
	 //   Boolean v=logo.isDisplayed();
	  //  System.out.println(v);
		
		 List<WebElement> headers=driver.findElements(By.className("nav-item"));
		System.out.println(headers.size());
	}

}
