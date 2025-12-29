package com.shopping.utilities;

import java.io.IOException;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.shopping.testcase.BaseClass;

public class ExtentReportWithListener extends BaseClass implements ITestListener {
	ExtentSparkReporter createreport;
	ExtentReports addtest;
	ExtentTest addlog;
	
	public void report()
	{
		createreport=new ExtentSparkReporter("11ambatch.html");
		addtest=new ExtentReports();
		addtest.attachReporter(createreport);
		ReadConfiguration rc=new ReadConfiguration();
		//Set Environment
		addtest.setSystemInfo("Operating_System", "Windows");
		addtest.setSystemInfo("Browser", rc.getBrowser());
		addtest.setSystemInfo("Browser_version", "123.33.44.55");
		addtest.setSystemInfo("Environment", "Testing");
		addtest.setSystemInfo("User", "Chani");
		//Set Configuration
		createreport.config().setReportName("Myextentreport");
		createreport.config().setDocumentTitle("Mynewreport");
		createreport.config().setTheme(Theme.STANDARD);
	}
		public void onStart(ITestContext Result)
	{
		report();
	}
	public void onTestSuccess(ITestResult Result)
	{
		addlog=addtest.createTest(Result.getName());
		addlog.log(Status.PASS, MarkupHelper.createLabel("my passed test case", ExtentColor.GREEN));
	}
	public void onTestFailure(ITestResult Result)
	{
		try {
			screenshot();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		String path="C:\\Users\\Muddassir Meer\\eclipse-workspace\\shopping261225\\Screenshots\\s1.png";
		addlog=addtest.createTest(Result.getName());
		addlog.log(Status.FAIL, MarkupHelper.createLabel("my failed test case", ExtentColor.RED));
		addlog.fail("Failed test case:"+addlog.addScreenCaptureFromPath(path));
		}
	public void onTestSkipped(ITestResult Result)
	{
		addlog=addtest.createTest(Result.getName());
		addlog.log(Status.SKIP, MarkupHelper.createLabel("my skipped test case", ExtentColor.YELLOW));
	}
	public void onTestFailedButWithinSuccessPercentage(ITestResult Result)
	{
		
	}
	public void onFinish(ITestContext Result)
	{
		addtest.flush();
	}

}
