package com.crm.orgtest;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.crm.basetest.BaseClass;
import com.crm.generic.fileutiltiy.ExcelUtility;
import com.crm.generic.javautility.JavaUtility;
import com.crm.generic.javautility.Manager;
import com.crm.pomrepo.CreatingNewOrganizationPage;
import com.crm.pomrepo.HomePage;
import com.crm.pomrepo.OrganizationInfoPage;
import com.crm.pomrepo.OrganizationPage;


public class CreateOrgTest extends BaseClass {

	@Test(groups= {"smokeTest","regressionTest"})
	public void createOrgTest() throws Throwable, IOException {
		Manager.getTest().log(Status.INFO, "Read the data from Excel");
		ExcelUtility eUtils=new ExcelUtility();
		JavaUtility jUtils=new JavaUtility();
		String orgName=eUtils.getDataFromExcel("OrgData", 1, 2)+jUtils.getRandomNmber();
		Manager.getTest().log(Status.INFO, "Navigate to Home Page");
		HomePage hp=new HomePage(driver);
		hp.getOrgLink().click();
		Manager.getTest().log(Status.INFO, "Navigate to Organization Page");
		OrganizationPage op=new OrganizationPage(driver);
		op.getCreateNewOrgBtn().click();
		Manager.getTest().log(Status.INFO, "Create a new Organization");
		CreatingNewOrganizationPage cop=new CreatingNewOrganizationPage(driver);
		cop.createOrg(orgName);
		Manager.getTest().log(Status.INFO, orgName+"===>Create a new Organization");
		OrganizationInfoPage oip=new OrganizationInfoPage(driver);
		String headerInfo=oip.getHeaderMsg().getText();
		Assert.assertEquals(true, headerInfo.contains(orgName));
	}
	
	@Test(groups="regressionTest")
	public void createOrgWithIndustryTest() throws  Throwable {
		ExcelUtility eUtils=new ExcelUtility();
		JavaUtility jUtils=new JavaUtility();
		String industryName=eUtils.getDataFromExcel("OrgData",4,3);
		String industryType=eUtils.getDataFromExcel("OrgData",4,4) ;
		String OrgName=eUtils.getDataFromExcel("OrgData",4,2) + jUtils.getRandomNmber();
		HomePage hp=new HomePage(driver);
		hp.getOrgLink();
		OrganizationPage op=new OrganizationPage(driver);
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(20));
		wait.until(ExpectedConditions.elementToBeClickable(op.getCreateNewOrgBtn()));
	    op.getCreateNewOrgBtn().click();
	    CreatingNewOrganizationPage cop=new CreatingNewOrganizationPage(driver);
	    cop.createOrg(OrgName,industryName, industryType);;
		String actualIndustry = driver.findElement(By.id("dtlview_Industry")).getText();
		Assert.assertEquals(true, actualIndustry.equals(industryName));
		String actualType = driver.findElement(By.id("dtlview_Type")).getText();
		Assert.assertEquals(true, actualType.equals(industryType) );	
	}
	
	@Test(groups="regressionTest")
	public void createOrgWithPhoneTest() throws Throwable, IOException {
		ExcelUtility eUtils=new ExcelUtility();
	    JavaUtility jUtils=new JavaUtility();
		String OrgName=eUtils.getDataFromExcel("OrgData",7,2) + jUtils.getRandomNmber();
		String Phone=eUtils.getDataFromExcel("OrgData",7,3);
		HomePage hp = new HomePage(driver);
		hp.getOrgLink().click();
	    OrganizationPage op=new OrganizationPage(driver);
	    op.getCreateNewOrgBtn().click();
	    CreatingNewOrganizationPage cop=new CreatingNewOrganizationPage(driver);
	    cop.createOrg(OrgName,Phone);
		String actualPhoneNum = driver.findElement(By.id("dtlview_Phone")).getText();
		Assert.assertEquals(true, actualPhoneNum.equals(Phone));
	}
	
	
}
