package XPATH;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class xpathdemo {

	public static void main(String[] args) {
		
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		
		//WebElement var=driver.findElement(By.name("q"));	
		//var.sendKeys("Macbook");
	
	    driver.findElement(By.xpath("//input[@name='username' and @placeholder='Username']")).sendKeys("IPHONE");
	}

}
