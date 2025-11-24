package com.comcast.crm.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.comcast.crm.generic.webdriverutility.WebdriverUtility;

public class ProductsInformationPage {

	WebDriver driver;
	WebdriverUtility wLib;

	public ProductsInformationPage(WebDriver driver,WebdriverUtility wLib)
	{
		this.wLib=wLib;
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(className="lvtHeaderText")
	private WebElement headerInfo;
	
	@FindBy(id="mouseArea_Product Name")
	private WebElement productName;
	
	@FindBy(id="mouseArea_Product Category")
	private WebElement productCategory;
	
	@FindBy(xpath="//td[text()='Product Image']/following-sibling::td/img")
	private WebElement productImg;
	
	@FindBy(name="Edit")
	private WebElement editButton;
	
	@FindBy(name="productname")
	private WebElement productNameEdit;
	
	@FindBy(name="Delete")
	private WebElement deleteButton;
	
	@FindBy(name="Duplicate")
	private WebElement duplicateButton;
	
	@FindBy(name="button")
	private WebElement saveButton;
	
	@FindBy(id = "mouseArea_Vendor Name")
	private WebElement vendorsName;
	
	@FindBy(linkText = "Sign Out")
	private WebElement signOutLink;
	
	@FindBy(xpath = "//img[@src='themes/softed/images/user.PNG']")
	private WebElement profileIcon;
	
	@FindBy(xpath="//img[@src='themes/softed/images/Home.PNG']")
	private WebElement homeIcon;

	
	public String getHeaderInfo() {
		return headerInfo.getText();
	}

	public String getProductName() {
		return productName.getText();
	}

	public String getProductCategory() {
		return productCategory.getText();
	}

	public String getProductImg() {
		return productImg.getText();
	}
	
	public String getVendorsName() {
		return vendorsName.getText();
	}
	
	public void clickOnEdit()
	{
		editButton.click();
	}
	
	public void clickOnDelete()
	{
		deleteButton.click();
	}
	
	public void editProductName(String proName)
	{
		productNameEdit.clear();
		productNameEdit.sendKeys(proName);
		saveButton.click();
	}
	
	public void duplicateProductName(String proName)
	{
		duplicateButton.click();
		productNameEdit.clear();
		productNameEdit.sendKeys(proName);
		saveButton.click();
	}
	
	public void clickOnSignOut() {
		wLib.moveToElementMouseAction(driver, profileIcon);
		signOutLink.click();

	}
	
	public void clickOnHomeIcon() {
		homeIcon.click();

	}

}
	
