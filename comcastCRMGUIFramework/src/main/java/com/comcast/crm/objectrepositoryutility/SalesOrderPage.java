package com.comcast.crm.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SalesOrderPage {
	
	WebDriver driver;
	public SalesOrderPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(xpath="//img[contains(@alt,'Create Sales')]")
	private WebElement createSalesOrderIcon;
	
	public void clickOnCreateSalesOrderIcon() {
		createSalesOrderIcon.click();
	}
	
}
