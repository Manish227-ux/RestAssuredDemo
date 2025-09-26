package api.utilities;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentReportManager implements ITestListener{
	
	ExtentSparkReporter reporter;
	ExtentReports extent;
	ExtentTest test;
	
	public void onStart(ITestContext context) {
		
		
		String timeStamp = new SimpleDateFormat("yyyy.MM.dd.h.mm.ss a").format(new Date());
		String name = "Test_Report_" + timeStamp +".html";
		
		reporter = new ExtentSparkReporter(".\\reports\\"+name);
		reporter.config().setDocumentTitle("API Testing");
		reporter.config().setReportName("RestAssured");
		reporter.config().setTheme(Theme.DARK);
		
		extent = new ExtentReports();
		
		extent.attachReporter(reporter);
		extent.setSystemInfo("Application name", "Pet Store");
		extent.setSystemInfo("Tester Name", "Manish");
		
		System.out.println("Report generation started");
		
	}
	
	
		
	public void onTestStart(ITestResult result) {
		test = extent.createTest(result.getName());
	}

	public void onTestSuccess(ITestResult result) {
		
		
		test.log(Status.PASS, "PASS");
	}
	public void onTestFailure(ITestResult result) {
		
		test.log(Status.FAIL, "FAIL");
		test.log(Status.FAIL, result.getThrowable());
	}
	public void onTestSkipped(ITestResult result) {
		
		test.log(Status.SKIP, "SKIP");
		test.log(Status.SKIP, result.getThrowable());
	}
	
	public void onFinish(ITestContext context) {
		
		extent.flush();
	}

}
