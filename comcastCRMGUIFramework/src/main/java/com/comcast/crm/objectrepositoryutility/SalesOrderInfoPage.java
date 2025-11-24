package com.comcast.crm.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.comcast.crm.generic.webdriverutility.WebdriverUtility;

public class SalesOrderInfoPage {
	
	WebdriverUtility wLib;
	WebDriver driver;
	public SalesOrderInfoPage(WebDriver driver,WebdriverUtility wLib)
	{
		this.wLib=wLib;
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}

	
	@FindBy(className="lvtHeaderText")
	private WebElement headerInfo;
	
	@FindBy(id="mouseArea_Subject")
	private WebElement subjectName;
	
	@FindBy(name="subject")
	private WebElement editSubjectTF;
	
	@FindBy(name="Edit")           
	private WebElement editButton;
	
	@FindBy(name="Duplicate")
	private WebElement duplicateButton;
	
	@FindBy(name="button")
	private WebElement saveButton;
	
	@FindBy(name="Delete")
	private WebElement deleteButton;
	
	@FindBy(xpath = "//img[@src='themes/softed/images/user.PNG']")
	private WebElement profileIcon;
	
	@FindBy(linkText = "Sign Out")
	private WebElement signOutLink;
	
	@FindBy(xpath="//input[@name='contact_name']/following-sibling::img")
	private WebElement contactNameTF;

	public String getHeaderInfo() {
		return headerInfo.getText();
	}

	public String getSubjectName() {
		return subjectName.getText();
	}

	public void editSalesOrder(String subject) {
		 editButton.click();
		 editSubjectTF.clear();
		 editSubjectTF.sendKeys(subject);	 
		 
	}


	public void duplicateSalesOrder(String salesOrder)
	{
		duplicateButton.click();
		editSubjectTF.clear();
		editSubjectTF.sendKeys(salesOrder);
		
	}
	
	public void clickOnDeleteButton() {
		 deleteButton.click();
	}
	
	public void clickOnSaveButton()
	{
		saveButton.click();
	}

	public String getContactNameTF() {
		return contactNameTF.getText();
	}
	
	public void clickOnSignOut() {
		wLib.moveToElementMouseAction(driver, profileIcon);
		signOutLink.click();

	}
	
	
}
