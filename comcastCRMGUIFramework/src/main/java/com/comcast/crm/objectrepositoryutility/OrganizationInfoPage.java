package com.comcast.crm.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class OrganizationInfoPage {

	WebDriver driver;

	public OrganizationInfoPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(className = "dvHeaderText")
	private WebElement headerInfo;

	@FindBy(id = "mouseArea_Organization Name")
	private WebElement orgName;

	@FindBy(id = "mouseArea_Phone")
	private WebElement phoneNum;

	@FindBy(id = "mouseArea_Industry")
	private WebElement industry;

	@FindBy(id = "mouseArea_Type")
	private WebElement type;

	@FindBy(linkText = "Products")
	private WebElement productLink;

	@FindBy(xpath = "//img[@src='themes/softed/images/Home.PNG']")
	private WebElement homeIcon;

	public String getOrgName() {
		return orgName.getText();
	}

	public String getHeaderInfo() {
		return headerInfo.getText();
	}

	public String getPhoneNum() {
		return phoneNum.getText();
	}

	public String getIndustry() {
		return industry.getText();
	}

	public String getType() {
		return type.getText();
	}

	public void clickHomeIcon() {
		homeIcon.click();
	}

	public void clickOnProductLink() {
		productLink.click();
	}

	

}
