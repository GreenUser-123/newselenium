package pageobject;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Loginmainclass {
	WebDriver driver;

@BeforeClass
void setup() {
	driver=new ChromeDriver();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	
}

@Test
void testmethod() {
	Loginpage2 lp=new Loginpage2(driver);
	lp.setusername("Admin");
	lp.password("Admin123");
	lp.clickpage();
	
}
@AfterClass
void teardown() {
	driver.quit();
}
}
