package com.comcast.crm.objectrepositoryutility;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class OrganizationsPage {

	WebDriver driver;
    public OrganizationsPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
    }
    
    @FindBy(id="search_txt")
	private WebElement searchOrgTF;
    
	@FindBy(xpath="//img[contains(@alt,'Create')]")
	private WebElement createOrgImg;
	
	public void getCreateOrgImg() {
		createOrgImg.click();
	}	
	
	public void serachOrgName(String orgName) {
		searchOrgTF.sendKeys(orgName,Keys.ENTER);
	}
}
