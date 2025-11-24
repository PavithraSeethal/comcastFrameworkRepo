package com.comcast.crm.objectrepositoryutility;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.comcast.crm.generic.webdriverutility.JavaUtility;
import com.comcast.crm.generic.webdriverutility.WebdriverUtility;

public class CreatingNewContactPage {

	WebDriver driver;
	WebdriverUtility wLib;
	JavaUtility jLib;

	public CreatingNewContactPage(WebDriver driver,WebdriverUtility wLib) {
		this.wLib=wLib;
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(name = "firstname")
	private WebElement firstNameTF;
	
	@FindBy(name = "lastname")
	private WebElement lastNameTF;

	@FindBy(xpath = "//input[@name='account_name']/following-sibling::img")
	private WebElement orgNameIcon;

	@FindBy(name = "support_start_date")
	private WebElement startDateTF;

	@FindBy(name = "support_end_date")
	private WebElement endDateTF;

	@FindBy(name = "button")
	private WebElement saveButton;

	public void createContact(String firstName,String lastName) {
		firstNameTF.sendKeys(firstName);
		lastNameTF.sendKeys(lastName);
		saveButton.click();

	}

	public void enterContactDetails(String firstName,String lastName)
	{
		firstNameTF.sendKeys(firstName);
		lastNameTF.sendKeys(lastName);
		orgNameIcon.click();
	}
		
	public void createContactWithSupportDate(String firstName,String lastName) {
		firstNameTF.sendKeys(firstName);
		lastNameTF.sendKeys(lastName);
	}
	
	public void enterSupportDate(String startDate, String endDate) {
		startDateTF.sendKeys(startDate);
		endDateTF.sendKeys(endDate);
	}
	
	public void saveButton() {
		saveButton.click();
	}
	
	
}
