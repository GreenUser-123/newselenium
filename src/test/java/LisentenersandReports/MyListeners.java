package LisentenersandReports;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class MyListeners implements ITestListener{
	
	 public void onStart(ITestContext context) {
		   System.out.println("Test started");
		  }

	
	public void onTestStart(ITestResult result) {
		System.out.println("Test method started");
	  }
	
	 public void onTestSuccess(ITestResult result) {
		 System.out.println("Test success");
		  }
	 
	 public void onTestFailure(ITestResult result) {
		 System.out.println("Test success");
		  }



}
