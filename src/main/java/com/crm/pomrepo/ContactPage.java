package com.crm.pomrepo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ContactPage extends BasePage{	
	public ContactPage(WebDriver driver) {
		super(driver);
	}

	@FindBy(xpath = "//img[@title='Create Contact...']")
	private WebElement createNewContactBtn;
	
	@FindBy(name="accountname")
	private WebElement selectOrgBtn;

	public WebElement getCreateNewContactBtn() {
		return createNewContactBtn;
	}

}
