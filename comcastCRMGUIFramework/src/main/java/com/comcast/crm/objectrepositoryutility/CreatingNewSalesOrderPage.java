package com.comcast.crm.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CreatingNewSalesOrderPage {

	WebDriver driver;

	public CreatingNewSalesOrderPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(name = "subject")
	private WebElement subjectTF;

	@FindBy(name = "bill_street")
	private WebElement billingAdressTF;

	@FindBy(name = "ship_street")
	private WebElement shippingAdressTF;

	@FindBy(xpath = "//input[@name='account_name']/following-sibling::img")
	private WebElement orgNameIcon;

	@FindBy(xpath = "//input[@id='productName1']/following-sibling::img")
	private WebElement productsIcon;

	@FindBy(name = "button")
	private WebElement saveButton;
	
	@FindBy(xpath="//input[@name='contact_name']/following-sibling::img")
    private WebElement contactNameIcon;           
	
	@FindBy(id = "qty1")
	private WebElement quantityTF;

	@FindBy(name = "sostatus")
	private WebElement statusDD;

	public void getSubjectTF(String subjectName) {
		subjectTF.sendKeys(subjectName);

	}

	public WebElement clickOnStatusDD() {
		return statusDD;
	}

	public void getAdressTF(String billAdress,String shipAdress) {
		billingAdressTF.sendKeys(billAdress);
		shippingAdressTF.sendKeys(shipAdress);
	}

	public void clickOnOrgNameIcon() {
		orgNameIcon.click();
	}

	public void clickOnProductNameIcon() {
		productsIcon.click();
	}

	public void getSaveButton() {
		saveButton.click();
	}

	public void getQuantityTF(String qty) {
		quantityTF.sendKeys(qty);;
	}
	
	public void clickOnContactIcon() {
		contactNameIcon.click();
	}

}
