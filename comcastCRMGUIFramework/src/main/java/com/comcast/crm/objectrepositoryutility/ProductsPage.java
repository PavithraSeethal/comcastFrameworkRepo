package com.comcast.crm.objectrepositoryutility;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.comcast.crm.generic.webdriverutility.WebdriverUtility;

public class ProductsPage {

	WebDriver driver;
	WebdriverUtility wLib;

	public ProductsPage(WebDriver driver, WebdriverUtility wLib) {
		this.wLib = wLib;
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//img[@alt='Create Product...']")
	private WebElement creteProductImg;

	@FindBy(id = "search_txt")
	private WebElement seachTF;

	@FindBy(id = "bas_searchfield")
	private WebElement searchFilterDD;

	@FindBy(name = "search_text")
	private WebElement searchTF;

	@FindBy(xpath = "//input[@value='Delete']")
	private WebElement deleteButton;

	public void clickOnCreateProduct() {
		creteProductImg.click();
	}

	public void searchProduct(String productName) {
		seachTF.sendKeys(productName, Keys.ENTER);
	}

	public void deleteProduct(String value, String pName) {
		wLib.selectByValue(searchFilterDD, value);
		searchTF.sendKeys(pName, Keys.ENTER);
		driver.findElement(By.xpath("//a[.='" + pName + "']/../..//input[@type='checkbox']")).click();
		deleteButton.click();
		wLib.getAlertPopUpText(driver);
		wLib.AcceptAlertPopUp(driver);
		

	}

}
