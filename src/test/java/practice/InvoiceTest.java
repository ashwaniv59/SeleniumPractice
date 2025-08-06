package practice;

import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.crm.basetest.BaseClass;
@Listeners(com.crm.listenerutility.ListenerImplementation.class)
public class InvoiceTest extends BaseClass {
	
	@Test
	public void createInvoiceTest() {
		String date=new Date().toString().replace(" ", "_").replace(":", "_");
		ExtentSparkReporter spark = new ExtentSparkReporter("./AdvanceReport/report_"+date);
		spark.config().setDocumentTitle("CRM Test Suite Results");
		spark.config().setReportName("CRM Report");
		spark.config().setTheme(Theme.DARK);
		ExtentReports report=new ExtentReports();
		report.attachReporter(spark);
		report.setSystemInfo("OS","Windows-10");
		report.setSystemInfo("Browser","Chrome-100");
		ExtentTest test=report.createTest("createInvoiceTestll");
		test.log(Status.INFO,"login to app");
		test.log(Status.INFO, "navigate to contact page");
		test.log(Status.INFO,"create contact");
		TakesScreenshot ts=(TakesScreenshot)BaseClass.sDriver;
		String fielPath=ts.getScreenshotAs(OutputType.BASE64);
		if("HDFC".equals("HFDC")) {
			test.log(Status.PASS,"contact is created");
			System.out.println(date);
		}
		else {
			test.addScreenCaptureFromBase64String(fielPath, "FailedSS"+date);
			System.out.println(date);
		}
		report.flush();
	}	
	
}
