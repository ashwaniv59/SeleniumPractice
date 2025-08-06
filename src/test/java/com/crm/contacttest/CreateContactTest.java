package com.crm.contacttest;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.crm.basetest.BaseClass;
import com.crm.generic.fileutiltiy.ExcelUtility;
import com.crm.generic.javautility.JavaUtility;
import com.crm.pomrepo.ContactPage;
import com.crm.pomrepo.CreatingNewContactPage;
import com.crm.pomrepo.CreatingNewOrganizationPage;
import com.crm.pomrepo.HomePage;
import com.crm.pomrepo.OrganizationPage;

public class CreateContactTest extends BaseClass{
	
	@Test(groups= {"smokeTest","regressionTest"})
	public void createContactTest() throws Throwable, Throwable {
		ExcelUtility eUtils=new ExcelUtility();
	    JavaUtility jUtils=new JavaUtility();
		String LastName=eUtils.getDataFromExcel("Contact",1,2) + jUtils.getRandomNmber() ;
		HomePage hp=new HomePage(driver);
	    hp.getContactLink().click();
	    ContactPage cp=new ContactPage(driver);
	    cp.getCreateNewContactBtn().click();
	    CreatingNewContactPage cnp=new CreatingNewContactPage(driver);
	    cnp.createNewContact(LastName);
	    String actualLastName = driver.findElement(By.id("dtlview_Last Name")).getText();
	    Assert.assertEquals(true, actualLastName.equals(LastName));	
	}
	
	@Test(groups= "regressionTest")
	public void createContactWithOrgTest() throws Throwable, Throwable {
		ExcelUtility eUtils = new ExcelUtility();
		JavaUtility jUtils = new JavaUtility();
		String LastName = eUtils.getDataFromExcel("Contact", 7, 2) + jUtils.getRandomNmber();
		String OrgName = eUtils.getDataFromExcel("Contact", 7, 3) + jUtils.getRandomNmber();
		HomePage hp = new HomePage(driver);
		hp.getOrgLink().click();
		OrganizationPage op = new OrganizationPage(driver);
		op.getCreateNewOrgBtn().click();
		CreatingNewOrganizationPage cop = new CreatingNewOrganizationPage(driver);
		cop.createOrg(OrgName);
		String headerInfo = driver.findElement(By.xpath("//span[@class='dvHeaderText']")).getText();
		Assert.assertEquals(true, headerInfo.contains(OrgName));
		hp.getContactLink().click();
		ContactPage cp = new ContactPage(driver);
		cp.getCreateNewContactBtn().click();
		CreatingNewContactPage cnp = new CreatingNewContactPage(driver);
		cnp.createNewContactWithOrg(driver,LastName,OrgName);
		String headerMsg = driver.findElement(By.xpath("//span[@class='dvHeaderText']")).getText();
		Assert.assertEquals(true, headerMsg.contains(LastName));
		String actualOrgName = driver.findElement(By.id("mouseArea_Organization Name")).getText();
		Assert.assertEquals(true, actualOrgName.trim().equals(OrgName));
	}
	
	@Test(groups="regressionTest")
	public void createContactWithSupportDateTest() throws Throwable, Throwable {
		ExcelUtility eUtils = new ExcelUtility();
		JavaUtility jUtils = new JavaUtility();
		String LastName=eUtils.getDataFromExcel("Contact",4,2) + jUtils.getRandomNmber() ;
		HomePage hp=new HomePage(driver);
		hp.getContactLink().click();
	    String startDate = jUtils.getSystemDate();
	    String endDate = jUtils.getRequiredDate(30);
	    ContactPage cp=new ContactPage(driver);
	    cp.getCreateNewContactBtn().click();;
	    CreatingNewContactPage cnp=new CreatingNewContactPage(driver);
	    cnp.createNewContactWithSupportDate(LastName, startDate, endDate);
	    String actualLastName = driver.findElement(By.id("dtlview_Last Name")).getText();
	    Assert.assertEquals(actualLastName, LastName);
	    String startD = driver.findElement(By.id("dtlview_Support Start Date")).getText();
	    Assert.assertEquals(startDate,startD); 
	    String endD = driver.findElement(By.id("dtlview_Support End Date")).getText();
	    Assert.assertEquals(endDate,endD);	
		}
}
