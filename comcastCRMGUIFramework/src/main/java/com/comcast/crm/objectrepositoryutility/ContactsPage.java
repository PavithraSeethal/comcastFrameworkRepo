package com.comcast.crm.objectrepositoryutility;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ContactsPage {
   
	WebDriver driver;
	public ContactsPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//img[@alt='Create Contact...']")
	private WebElement createContactImg;
	
	@FindBy(id="search_txt")
	private WebElement searchTF;
	
	public void clickOnCreateContactImg() {
		createContactImg.click();
	}
	
	public void searchContact(String lastname) {
		searchTF.sendKeys(lastname,Keys.ENTER);
		
	}
	
	
	
	
}
