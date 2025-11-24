package com.comcast.crm.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.comcast.crm.generic.webdriverutility.WebdriverUtility;

public class HomePage {

	WebDriver driver;
	WebdriverUtility wLib;

	public HomePage(WebDriver driver, WebdriverUtility wLib) {
		this.wLib = wLib;
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	
	@FindBy(linkText = "Organizations")
	private WebElement organizationsLink;

	@FindBy(linkText = "Contacts")
	private WebElement contactsLink;

	@FindBy(linkText = "Products")
	private WebElement productsLink;

	@FindBy(linkText = "More")
	private WebElement moreLink;

	@FindBy(linkText = "Sales Order")
	private WebElement salesOrderLink;
	
	@FindBy(linkText = "Vendors")
	private WebElement vendorsLink;
	
	@FindBy(xpath="//img[@src='themes/softed/images/user.PNG']")
	private WebElement profileIcon;
	
	@FindBy(linkText="Sign Out")
	private WebElement signOutLink;

	public void getOrganizationsLink() {
		organizationsLink.click();	
	}

	public void getContactsLink() {
		contactsLink.click();
	}

	public void getProductsLink() {
		productsLink.click();
	}

	public WebElement getMoreLink() {
		return moreLink;
	}

	public void getSalesOrderLink() {
		salesOrderLink.click();
	}
	
	public void getVendorsLink() {
		vendorsLink.click();
	}

    public void clickOnSignOut() {
    	wLib.moveToElementMouseAction(driver, profileIcon);
    	signOutLink.click();
    	
    }
	

}
