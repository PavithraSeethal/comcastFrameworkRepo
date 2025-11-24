package com.comcast.crm.objectrepositoryutility;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.comcast.crm.generic.webdriverutility.WebdriverUtility;

public class VendorsPage {

	WebDriver driver;
	
	public VendorsPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath = "//img[contains(@alt,'Create Vendor')]")
	private WebElement createVendorsIcon;
	
	@FindBy(id = "search_txt")
	private WebElement searchTF;
	
	
	public void clickOnCreateVendors() {
		createVendorsIcon.click();
	}
	
	public void searchVendors(String vendorsName) {
		searchTF.sendKeys(vendorsName,Keys.ENTER);
		driver.findElement(By.xpath("//a[text()='"+vendorsName+"']")).click();
	}
	
}
