package TestNGdemo;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

/*
1)login---@BeforeMethod
2)search---@Test
3)logout---@Aftermethod
4)login
5)Advanced search--@Test
6)Logout

*/
public class Annotationdemo1 {
	
	@BeforeMethod
	void login(){
		System.out.println("This is login");
	}
	
	@Test
	void search() {
		System.out.println("This is search");
	}
	
	@Test
	void advancesearch() {
		System.out.println("This is search");
	}
	
	@AfterMethod
	void logout() {
		System.out.println("This is Logout");
	}

}
