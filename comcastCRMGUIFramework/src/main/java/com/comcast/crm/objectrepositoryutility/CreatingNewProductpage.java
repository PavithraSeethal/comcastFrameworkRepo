package com.comcast.crm.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.comcast.crm.generic.webdriverutility.WebdriverUtility;

public class CreatingNewProductpage {

	WebDriver driver;
	WebdriverUtility wLib;

	public CreatingNewProductpage(WebDriver driver, WebdriverUtility wLib) {
		this.wLib = wLib;
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(name = "productname")
	private WebElement productNameTF;

	@FindBy(name = "productcategory")
	private WebElement productCategoryDD;

	@FindBy(xpath = "//input[@name='vendor_name']/following-sibling::img")
	private WebElement vendorsNameIcon;

	@FindBy(id = "my_file_element")
	private WebElement chooseFileButton;

	@FindBy(name = "button")
	private WebElement saveButton;

	public void createProduct(String productName) {
		productNameTF.sendKeys(productName);
		saveButton.click();
	}

	public void createProductWithCategory(String productName, String value) {
		productNameTF.sendKeys(productName);
		wLib.selectByValue(productCategoryDD, value);
		saveButton.click();
	}

	public void createProductwithImg(String productName, String imgPath, String vendorUrl, String vendorName,
			String productUrl) {
		productNameTF.sendKeys(productName);
		productCategoryDD.click();
		vendorsNameIcon.click();
		wLib.switchToNewBrowserBasedOnURL(driver, vendorUrl);
		VendorsPage vp = new VendorsPage(driver);
		vp.searchVendors(vendorName);
		wLib.switchToNewBrowserBasedOnURL(driver, productUrl);
		chooseFileButton.sendKeys(imgPath);
		saveButton.click();
	}

}
