package LisentenersandReports;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentReportManager implements ITestListener {
	
	public ExtentSparkReporter sparkreporter; //to create UI of the report
	public ExtentReports Extent;//To create common info on the report
	public ExtentTest test; //create test case entries in the report and update the status of test method
	
	public void onStart(ITestContext context) {
		
		sparkreporter=new ExtentSparkReporter("C:/Automation/myworkspace/Seleniumwebdriver/newselenium/reports1" +"/myreport.html" );
		
		sparkreporter.config().setDocumentTitle("Automation Report"); //Title of report
		sparkreporter.config().setReportName("Functional Testing"); //Name of report
		sparkreporter.config().setTheme(Theme.DARK);
		
		Extent=new ExtentReports();
		Extent.attachReporter(sparkreporter);
		
		Extent.setSystemInfo("Computer name","LocalHost");
		Extent.setSystemInfo("Environment","QA");
		Extent.setSystemInfo("Tester Name","Tharun");
		Extent.setSystemInfo("os","Window11");
		Extent.setSystemInfo("Browser Name","Chrome");
		
	}
	
	public void onTestSuccess(ITestResult result) {
		test= Extent.createTest(result.getName());
		test.log(Status.PASS, "Test Case Passed is:" +result.getName());
	}
	
	public void onTestFailure(ITestResult result) {
		test = Extent.createTest(result.getName());
		test.log(Status.FAIL, "Test Case failed is :" +result.getName());
		test.log(Status.FAIL, "Test case failed cause of:" + result.getThrowable());
	}
	
	public void onTestSkipped(ITestResult result) {
		test = Extent.createTest(result.getName());
		test.log(Status.SKIP, "Test Case failed is :" +result.getName());
	}
	
	public void onFinish(ITestContext context) {
		Extent.flush();
    }


}
