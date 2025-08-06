package com.crm.generic.javautility;
import java.sql.Connection;
import org.openqa.selenium.WebDriver;
import com.aventstack.extentreports.ExtentTest;
public class Manager {
	
	private static volatile Manager instance;
	private static ThreadLocal<ExtentTest> tlTest=new ThreadLocal<ExtentTest>();
	private static ThreadLocal<WebDriver> tlDriver=new ThreadLocal<WebDriver>();
	private static ThreadLocal<Connection> tlConn=new ThreadLocal<Connection>();
	
	private Manager() {}
	public static Manager getInstance(Manager instance) {
		if(instance==null) {
			synchronized(Manager.class) {
				if(instance==null) {
					instance=new Manager();
				}
			}
		}
		return instance;
	}
	
	public static ExtentTest getTest() {
		return tlTest.get();
	}
	public static void setTest(ExtentTest actTest) {
		tlTest.set(actTest);
	}
	public static WebDriver getDriver() {
		return tlDriver.get();
	}
	public static void setDriver(WebDriver actDriver) {
		tlDriver.set(actDriver);
	}
	public static Connection getConn() {
		return tlConn.get();
	}
	public static void setConn(Connection conn) {
		tlConn.set(conn);
	}
}
