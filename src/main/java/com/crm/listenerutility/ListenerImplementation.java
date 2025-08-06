package com.crm.listenerutility;

import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.crm.basetest.BaseClass;
import com.crm.generic.javautility.Manager;

public class ListenerImplementation implements ITestListener, ISuiteListener {
	ExtentSparkReporter spark;
	ExtentReports report;
	public static ExtentTest test;
	
	public void onStart(ISuite suite) {
		String date=new Date().toString().replace(" ", "_").replace(":", "_");
		System.out.println("Report Configuration");
		spark=new ExtentSparkReporter("./AdvanceReport/report"+"_"+date+".html");
		spark.config().setDocumentTitle("CRM Test Suite Result");
		spark.config().setReportName("CRM Report");
		spark.config().setTheme(Theme.DARK);
		
		report=new ExtentReports();
		report.attachReporter(spark);
		report.setSystemInfo("OS", "window_10");
		report.setSystemInfo("Browser", "Chrome_10");
	}
	
	public void  onFinish(ISuite suite) {
		System.out.println("Report Backup");
		report.flush();
	}
	
	public void onTestStart(ITestResult result) {
		System.out.println("=====>"+result.getMethod().getMethodName()+"<=====Start=====>");
		test=report.createTest(result.getMethod().getMethodName());
		Manager.setTest(test);
		test.log(Status.INFO, result.getMethod().getMethodName()+"===> Started <===");
	}
	
	public void onTestSuccess(ITestResult result) {
		System.out.println("=====>"+result.getMethod().getMethodName()+"<=====End=====>");
		test.log(Status.PASS, result.getMethod().getMethodName()+"===> COMPLETED <===");

	}
	public void onTestFailure(ITestResult result) {
		String date=new Date().toString().replace(" ", "_").replace(":", "_");
		String testName=result.getMethod().getMethodName();
		TakesScreenshot ts = (TakesScreenshot)BaseClass.sDriver;
		String filePath=ts.getScreenshotAs(OutputType.BASE64);
		//File target=new File("./screenshots/"+testName+".png");
		String time=new Date().toString().replace(" ", "_").replace(":", "_");
		test.addScreenCaptureFromBase64String(filePath, testName+"_"+time);
		test.log(Status.FAIL, result.getMethod().getMethodName()+"===> FAILED <===");
	}
	 
	public void onTestSkipped(ITestResult result) {
		
	}
	
	public void onTestFailureButWithinSuccessPercentage(ITestResult result) {
		
	}
	
	public void onStart(ITestContext context) {
		
	}

	public void onFinish(ITestContext context) {
		
	}	
}
