package com.comcast.crm.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.comcast.crm.generic.webdriverutility.WebdriverUtility;

public class CreatingNewVendorsPage {

	WebDriver driver;
	
	public CreatingNewVendorsPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(name="vendorname")
	private WebElement vendorsNameTF;
	
	@FindBy(name="button")
	private WebElement saveButton;

	public void getVendorsNameTF(String vendorsName) {
		vendorsNameTF.sendKeys(vendorsName);;
	}
	
	public void getSaveButton() {
		 saveButton.click();
	}
	
}
