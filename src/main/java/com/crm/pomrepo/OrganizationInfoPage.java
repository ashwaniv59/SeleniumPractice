package com.crm.pomrepo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class OrganizationInfoPage extends BasePage {
    
	
	public OrganizationInfoPage(WebDriver driver) {
		super(driver);
	}

	@FindBy(className = "dvHeaderText")
	private WebElement headerMsg;
	
	@FindBy(id="dtlview_Organization Name")
	private WebElement VerifyOrg;

	public WebElement getHeaderMsg() {
		return headerMsg;
	}

	public WebElement getVerifyOrg() {
		return VerifyOrg;
	}
	
	
}
