package utility;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;

import org.testng.IAnnotationTransformer;
import org.testng.IRetryAnalyzer;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.annotations.ITestAnnotation;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class Listeners implements ITestListener
{
	public ExtentSparkReporter sparkReport;
	public ExtentReports extent;
	public ExtentTest test;
	

/*	@Override
	public boolean retry(ITestResult result) 
	{
		int count=1;
		int maxRetryCount=3;
		
		if(count<maxRetryCount)
		{
			count++;
			return true;
		}
		return false;
	}
	
	public void transform(ITestAnnotation annotation,Class classtest,Constructor constr, Method testmethod)
	{
		annotation.setRetryAnalyzer(Listeners.class);
	}
	
	*/
	public void onStart(ITestContext context)
	{
		sparkReport = new ExtentSparkReporter("./reports/testResults.html");
		
		sparkReport.config().setDocumentTitle("Automation testing Report");
		sparkReport.config().setReportName("Regression Testing");
		sparkReport.config().setTheme(Theme.DARK);
		
		extent = new ExtentReports();
		extent.attachReporter(sparkReport);
		
		extent.setSystemInfo("Name", "Karthik");
		extent.setSystemInfo("Environment", "QA");
		
		
	}
	
	public void onTestStart(ITestResult result)
	{
		
	}

	public void onTestSuccess(ITestResult result)
	{
		 test = extent.createTest(result.getName());
		 test.log(Status.PASS, "Test Case is passed : " + result.getName());
	}
	
	public void onTestFailure(ITestResult result)
	{
		test = extent.createTest(result.getName());
		test.log(Status.FAIL, "Test case is failed" + result.getName());
	}
	
	public void onTestSkipped(ITestResult result)
	{
		
	}
	
	public void onFinish(ITestContext context)
	{
		extent.flush();
	}
}
