package com.crm.basetest;



import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.*;

import com.crm.generic.databaseutility.DatabaseUtility;
import com.crm.generic.fileutiltiy.ExcelUtility;
import com.crm.generic.fileutiltiy.FileUtility;
import com.crm.generic.javautility.Manager;
import com.crm.generic.webdriverutility.WebDriverUtility;
import com.crm.pomrepo.HomePage;
import com.crm.pomrepo.LoginPage;

public class BaseClass {
	
	public DatabaseUtility dbUtils=new DatabaseUtility();
	public FileUtility fUtils=new FileUtility();
	public ExcelUtility eUtils=new ExcelUtility();
	public WebDriverUtility wUtils=new WebDriverUtility();
	public WebDriver driver=null;
	public static WebDriver sDriver=null;
	
	@BeforeSuite(groups= {"smokeTest","regressionTest"})
	public void configBeforeSuite() throws Throwable {
		dbUtils.closeDataBaseConnection();
		System.out.println("Server connected to DB successfully.");
	}
	//@Parameters("BROWSER")
	@BeforeClass(groups= {"smokeTest","regressionTest"})
	public void configBeforeClass() throws Throwable {
		String BROWSER=System.getProperty("browser");
				//fUtils.getDataFromPropertiesFile("browser");
		if(BROWSER.equals("chrome")) {
			driver=new ChromeDriver();
		}
		else if(BROWSER.equals("firefox")) {
			driver=new FirefoxDriver();
		}
		else if(BROWSER.equals("edge")) {
			driver=new EdgeDriver();
		}
		else {
			driver=new ChromeDriver();
		}
		sDriver=driver;
		Manager.setDriver(driver);
		System.out.println("Browser launch successfully");
	}
	@BeforeMethod(groups= {"smokeTest","regressionTest"})
	public void configBeforeMethod() throws Throwable {
		String URL=fUtils.getDataFromPropertiesFile("url");
		String USERNAME=fUtils.getDataFromPropertiesFile("username");
		String PASSWORD=fUtils.getDataFromPropertiesFile("password");
		LoginPage lp=new LoginPage(driver);
		wUtils.maximizeWindow(driver);
		wUtils.waitForPageToLoad(driver);
		lp.loginToApp(URL, USERNAME, PASSWORD);
		System.out.println("===login===");
	}
	@AfterMethod(groups= {"smokeTest","regressionTest"})
	public void configAfterMethod() {
		HomePage hp=new HomePage(driver);
		hp.logout();
		System.out.println("===logout===");
	}
	@AfterClass(groups= {"smokeTest","regressionTest"})
	public void confingAfterClass() {
		driver.quit();
		System.out.println("=======Browser closed successfully=====");
	}
	@AfterSuite(groups= {"smokeTest","regressionTest"})
	public void configAfterSuite() throws Throwable {
		dbUtils.closeDataBaseConnection();
		System.out.println("Server disconnected to DB successfully");		
	}
	
	

}
