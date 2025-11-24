package com.comcast.crm.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ContactInformationPage {

	WebDriver driver;
	public ContactInformationPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(className="dvHeaderText")
	private WebElement headerInfo;
	
	@FindBy(id="mouseArea_First Name")
	private WebElement firstName;
	
	@FindBy(id="mouseArea_Last Name")
	private WebElement lastName;
	
	@FindBy(id="mouseArea_Organization Name")
	private WebElement orgName;
	
	@FindBy(id="dtlview_Support Start Date")
	private WebElement startDate;
	
	@FindBy(id="mouseArea_Support End Date")
	private WebElement endDate;
	
	
	public String getheaderInfo() {
		return headerInfo.getText();
	}
	
	public String getFirstName() {
		return firstName.getText();
	}

	public String getLastName() {
		return lastName.getText();
	}

	public String getOrgName() {
		return orgName.getText();
	}

	public String getStartDate() {
		return startDate.getText();
	}

	public String getEndDate() {
		return endDate.getText();
	}
	
	
	
	
	
	
	
	
	
	
	
	
}
