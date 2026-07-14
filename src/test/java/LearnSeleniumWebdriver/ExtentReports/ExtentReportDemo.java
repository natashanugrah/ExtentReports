package LearnSeleniumWebdriver.ExtentReports;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReportDemo {

	ExtentReports extent;
	WebDriver driver;
	ExtentTest test;
	//String screenshot;
	
	@BeforeTest
	public void config() {
		// ExtentReports , ExtentSparkReporter
		// First: Create ExtentSparkReporter => The Helper Class
		String path = System.getProperty("user.dir") + "\\reports\\index.html";
		ExtentSparkReporter reporter = new ExtentSparkReporter(path);
		
		System.setProperty("webdriver.chrome.driver", "C:/bin/chromedriver.exe");
		driver = new ChromeDriver();
		
		
		reporter.config().setReportName("Web Automation Results");
		reporter.config().setDocumentTitle("Test Results");
		
		// Second: Create ExtentReports => The Main Class
		extent = new ExtentReports();
		extent.attachReporter(reporter); 
		extent.setSystemInfo("Tester", "Natasha");
		
	}
	
	
	public String captureScreenshot() {
	    return ((TakesScreenshot) driver)
	            .getScreenshotAs(OutputType.BASE64);
	}
	
	
	@Test
	public void initialDemo(){
		test = extent.createTest("Initial Demo");
		driver.get("https://rahulshettyacademy.com");
		System.out.println(driver.getTitle());
		
		
		// to add screenshot: test.addScreenCaptureFromBase64String(null)
		 test.info("Current Screen")
	      	.addScreenCaptureFromBase64String(captureScreenshot());
		
		driver.close();
		
		
		
		// To mark as fail on the test results: 
		test.fail("Result do not match");
		
		// To stop watching execution for extent results
		extent.flush();
		
	}
	
	@AfterMethod
	public void afterMethod(ITestResult result) {

	    if (result.getStatus() == ITestResult.FAILURE) {

	        test.fail("Failure Screenshot")
	            .addScreenCaptureFromBase64String(captureScreenshot());
	    }
	}
	
	
}
