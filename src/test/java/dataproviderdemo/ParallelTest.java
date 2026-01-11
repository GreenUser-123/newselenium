package dataproviderdemo;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class ParallelTest {
	
	 WebDriver driver;
	 
	@BeforeClass
	@Parameters({"browser"})
	void setup(String br) {
		
		switch(br){
		case "chrome":driver=new ChromeDriver();break;
		case "edge" :driver=new EdgeDriver();break;
		case "firefox":driver=new FirefoxDriver();break;
		default:System.out.println("Invalid browser");return;
		}
		driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	}
	
	@Test(priority=1)
	void testlogo() {
		boolean status=driver.findElement(By.xpath("//img[@alt='company-branding']")).isDisplayed();
		if(status=true) {
			Assert.assertTrue(status);
		}else {
			Assert.fail();
		}
		
	}
	@Test(priority=2)
	void Testtile() throws InterruptedException {
		String URL1= driver.getTitle();
		Assert.assertEquals(URL1,"OrangeHRM");
		Thread.sleep(3000);
	}
	
	@Test(priority=3)
	void Testurl() throws InterruptedException {
		String URL2=driver.getCurrentUrl();
		Assert.assertEquals(URL2,"https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		Thread.sleep(3000);
	}
	
	@AfterClass
	void Teardown(){
		driver.quit();
	}

}
