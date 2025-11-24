package com.comcast.crm.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.comcast.crm.generic.webdriverutility.WebdriverUtility;

public class CreatingNewOrganizationPage {

	WebDriver driver;
	WebdriverUtility wLib;

	public CreatingNewOrganizationPage(WebDriver driver, WebdriverUtility wLib) {
		this.wLib = wLib;
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(name = "accountname")
	private WebElement orgNameTF;

	@FindBy(name = "industry")
	private WebElement industryDD;

	@FindBy(name = "accounttype")
	private WebElement typeDD;

	@FindBy(name = "phone")
	private WebElement phoneNumTF;

	@FindBy(name = "button")
	private WebElement saveButton;

	public void createOrganizations(String orgName) {
		orgNameTF.sendKeys(orgName);
		saveButton.click();
	}

	public void createOrganizations(String orgName, String industry, String type) {
		orgNameTF.sendKeys(orgName);
		wLib.selectByValue(industryDD, industry);
		wLib.selectByValue(typeDD, type);
		saveButton.click();
	}

	public void createOrganizations(String orgName, String industry, String type, String phoneNum) {
		orgNameTF.sendKeys(orgName);
		wLib.selectByValue(industryDD, industry);
		wLib.selectByValue(typeDD, type);
		phoneNumTF.sendKeys(phoneNum);
		saveButton.click();
	}

}
