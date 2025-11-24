package com.comcast.crm.salesordertest;

import java.io.IOException;
import java.time.LocalDate;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.locators.RelativeLocator;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

import com.comcast.crm.basetest.BaseClassTest;
import com.comcast.crm.generic.fileUtility.ExcelUtility;
import com.comcast.crm.generic.fileUtility.FileUtility;
import com.comcast.crm.generic.webdriverutility.JavaUtility;
import com.comcast.crm.generic.webdriverutility.WebdriverUtility;
import com.comcast.crm.objectrepositoryutility.ContactsPage;
import com.comcast.crm.objectrepositoryutility.CreatingNewContactPage;
import com.comcast.crm.objectrepositoryutility.CreatingNewOrganizationPage;
import com.comcast.crm.objectrepositoryutility.CreatingNewProductpage;
import com.comcast.crm.objectrepositoryutility.CreatingNewSalesOrderPage;
import com.comcast.crm.objectrepositoryutility.HomePage;
import com.comcast.crm.objectrepositoryutility.LoginPage;
import com.comcast.crm.objectrepositoryutility.OrganizationInfoPage;
import com.comcast.crm.objectrepositoryutility.OrganizationsPage;
import com.comcast.crm.objectrepositoryutility.ProductsInformationPage;
import com.comcast.crm.objectrepositoryutility.ProductsPage;
import com.comcast.crm.objectrepositoryutility.SalesOrderInfoPage;
import com.comcast.crm.objectrepositoryutility.SalesOrderPage;

public class CreateSalesOrderTest extends BaseClassTest {

	@Test(groups="smoke")
	public void createEditDeleteSalesOrderTest() throws EncryptedDocumentException, IOException, InterruptedException {

		// productName read from excel
		String subject = eLib.getDataFromExcel("Sales Order", 1, 2);
		String status = eLib.getDataFromExcel("Sales Order", 1, 3);
		String orgName = eLib.getDataFromExcel("Sales Order", 1, 4) + jLib.getRandomNumber(100);
		String billingAdress = eLib.getDataFromExcel("Sales Order", 1, 5);
		String shippingAdress = eLib.getDataFromExcel("Sales Order", 1, 6);
		String productName = eLib.getDataFromExcel("Sales Order", 1, 7) + jLib.getRandomNumber(1000);
		String orgLink = eLib.getDataFromExcel("Sales Order", 1, 8);
		String orderLink = eLib.getDataFromExcel("Sales Order", 1, 9);
		String productLink = eLib.getDataFromExcel("Sales Order", 1, 10);
		String quantity = eLib.getDataFromExcel("Sales Order", 1, 11);
		String editSubject = eLib.getDataFromExcel("Sales Order", 1, 12);

		wLib.maximizeWindow(driver);
		wLib.waitForPageTOLoad(driver);
		driver.get(URL);

		// create organization
		HomePage hp = new HomePage(driver, wLib);
		hp.getOrganizationsLink();
		OrganizationsPage op = new OrganizationsPage(driver);
		op.getCreateOrgImg();
		CreatingNewOrganizationPage cnop = new CreatingNewOrganizationPage(driver, wLib);
		cnop.createOrganizations(orgName);
		Thread.sleep(2000);

		OrganizationInfoPage oip = new OrganizationInfoPage(driver);
		oip.clickHomeIcon();
		hp = new HomePage(driver, wLib);
		hp.getProductsLink();

		ProductsPage pp = new ProductsPage(driver, wLib);
		pp.clickOnCreateProduct();
		CreatingNewProductpage cnpp = new CreatingNewProductpage(driver, wLib);
		cnpp.createProduct(productName);

		// create sales order
		hp = new HomePage(driver, wLib);
		WebElement more = hp.getMoreLink();
		wLib.moveToElementMouseAction(driver, more);
		hp.getSalesOrderLink();

		SalesOrderPage sop = new SalesOrderPage(driver);
		sop.clickOnCreateSalesOrderIcon();
		CreatingNewSalesOrderPage cnso = new CreatingNewSalesOrderPage(driver);
		cnso.getSubjectTF(subject);

		WebElement statusDropdown = cnso.clickOnStatusDD();
		wLib.selectByValue(statusDropdown, status);

		cnso.clickOnOrgNameIcon();
		wLib.switchToNewBrowserBasedOnURL(driver, orgLink);
		op.serachOrgName(orgName);
		driver.findElement(By.xpath("//a[text()='" + orgName + "']")).click();
		wLib.AcceptAlertPopUp(driver);
		wLib.switchToNewBrowserBasedOnURL(driver, orderLink);

		cnso.getAdressTF(billingAdress, shippingAdress);

		cnso.clickOnProductNameIcon();
		wLib.switchToNewBrowserBasedOnURL(driver, productLink);
		pp.searchProduct(productName);
		driver.findElement(By.xpath("//a[text()='" + productName + "']")).click();
		wLib.switchToNewBrowserBasedOnURL(driver, orderLink);

		cnso.getQuantityTF(quantity);

		cnso.getSaveButton();

		SalesOrderInfoPage soip = new SalesOrderInfoPage(driver, wLib);
		String actSubjectName = soip.getHeaderInfo();
		
		Assert.assertTrue(actSubjectName.contains(subject), "Sales order is not created");
		Reporter.log("Sales order is created", true);

		// edit salesorder
		soip.editSalesOrder(editSubject);
		soip.clickOnSaveButton();

		String actEditSalesOrder = soip.getSubjectName();
		actEditSalesOrder = actEditSalesOrder.trim();

		Assert.assertEquals(actEditSalesOrder, editSubject, subject + " not edited to " + editSubject);
		Reporter.log(subject + " edited to " + editSubject, true);

		// delete sales order
		soip.clickOnDeleteButton();
		wLib.AcceptAlertPopUp(driver);
		System.out.println("Sales order is deleted");

	}
	
	@Test
	public void createSalesOrderWithContactDuplicateDeleteSalesOrderTest() throws InterruptedException, IOException {

		// testData read from excel
		String subject = eLib.getDataFromExcel("Sales Order", 4, 2);
		String status = eLib.getDataFromExcel("Sales Order", 4, 3);
		String orgName = eLib.getDataFromExcel("Sales Order", 4, 4) + jLib.getRandomNumber(100);
		String billingAdress = eLib.getDataFromExcel("Sales Order", 4, 5);
		String shippingAdress = eLib.getDataFromExcel("Sales Order", 4, 6);
		String productName = eLib.getDataFromExcel("Sales Order", 4, 7) + jLib.getRandomNumber(100);
		String firstName = eLib.getDataFromExcel("Sales Order", 4, 8);
		String lastName = eLib.getDataFromExcel("Sales Order", 4, 9) + jLib.getRandomNumber(100);
		String orgLink = eLib.getDataFromExcel("Sales Order", 4, 10);
		String orderLink = eLib.getDataFromExcel("Sales Order", 4, 11);
		String productLink = eLib.getDataFromExcel("Sales Order", 4, 12);
		String quantity = eLib.getDataFromExcel("Sales Order", 4, 13);
		String duplicatesalesOrder = eLib.getDataFromExcel("Sales Order", 4, 14);
		String contactUrl = eLib.getDataFromExcel("Sales Order", 4, 15);

		wLib.maximizeWindow(driver);
		wLib.waitForPageTOLoad(driver);
		driver.get(URL);

		// create organization
		HomePage hp = new HomePage(driver, wLib);
		hp.getOrganizationsLink();
		OrganizationsPage op = new OrganizationsPage(driver);
		op.getCreateOrgImg();
		CreatingNewOrganizationPage cnop = new CreatingNewOrganizationPage(driver, wLib);
		cnop.createOrganizations(orgName);
		Thread.sleep(2000);
		// create product
		OrganizationInfoPage oip = new OrganizationInfoPage(driver);
		oip.clickHomeIcon();
		hp = new HomePage(driver, wLib);
		hp.getProductsLink();

		ProductsPage pp = new ProductsPage(driver, wLib);
		pp.clickOnCreateProduct();
		CreatingNewProductpage cnpp = new CreatingNewProductpage(driver, wLib);
		cnpp.createProduct(productName);

		// create contact
		ProductsInformationPage pip = new ProductsInformationPage(driver, wLib);
		pip.clickOnHomeIcon();
		hp = new HomePage(driver, wLib);
		hp.getContactsLink();
		ContactsPage cp = new ContactsPage(driver);
		cp.clickOnCreateContactImg();
		CreatingNewContactPage cncp = new CreatingNewContactPage(driver, wLib);
		cncp.createContact(firstName, lastName);

		// click on sales order module
		hp = new HomePage(driver, wLib);
		WebElement more = hp.getMoreLink();
		wLib.moveToElementMouseAction(driver, more);
		hp.getSalesOrderLink();

		SalesOrderPage sop = new SalesOrderPage(driver);
		sop.clickOnCreateSalesOrderIcon();
		CreatingNewSalesOrderPage cnso = new CreatingNewSalesOrderPage(driver);
		cnso.getSubjectTF(subject);
		
		cnso.clickOnOrgNameIcon();
		wLib.switchToNewBrowserBasedOnURL(driver, orgLink);
		op.serachOrgName(orgName);
		driver.findElement(By.xpath("//a[text()='" + orgName + "']")).click();
		wLib.AcceptAlertPopUp(driver);
		wLib.switchToNewBrowserBasedOnURL(driver, orderLink);

		WebElement statusDropdown = cnso.clickOnStatusDD();
		wLib.selectByValue(statusDropdown, status);
		
		// to select contact
		cnso.clickOnContactIcon();
		wLib.switchToNewBrowserBasedOnURL(driver, contactUrl);
		cp = new ContactsPage(driver);
		cp.searchContact(lastName);
		driver.findElement(By.xpath("//a[text()='" + firstName + " " + lastName + "']")).click();
		wLib.AcceptAlertPopUp(driver);
		wLib.switchToNewBrowserBasedOnURL(driver, orderLink);
		
		cnso.getAdressTF(billingAdress, shippingAdress);

		cnso.clickOnProductNameIcon();
		wLib.switchToNewBrowserBasedOnURL(driver, productLink);
		pp.searchProduct(productName);
		driver.findElement(By.xpath("//a[text()='" + productName + "']")).click();
		wLib.switchToNewBrowserBasedOnURL(driver, orderLink);

		cnso.getQuantityTF(quantity);
		cnso.getSaveButton();

		// verify
		Thread.sleep(2000);
		SalesOrderInfoPage soip = new SalesOrderInfoPage(driver, wLib);
		String headerText = soip.getHeaderInfo();
		Assert.assertTrue(headerText.contains(subject),subject + "  Sales order header is not verified==Fail");
		Reporter.log(subject + "  Sales order header is verified==Pass",true);
		
		soip.duplicateSalesOrder(duplicatesalesOrder);
		cnso.getSaveButton();
		String actSubject = soip.getSubjectName().trim();
		Assert.assertEquals(actSubject, duplicatesalesOrder,"Sales Order is not duplicated");
		Reporter.log("Sales Order is duplicated",true);
		
		soip.clickOnDeleteButton();
		wLib.AcceptAlertPopUp(driver);
		System.out.println("Sales order is deleted");

	}
	
	@Test
	public void createSalesOrderwithOrgProduct() throws IOException, InterruptedException {
		
        String subject = eLib.getDataFromExcel("Sales Order", 7, 2);
		String status = eLib.getDataFromExcel("Sales Order", 7, 3);
		String orgName = eLib.getDataFromExcel("Sales Order", 7, 4) + jLib.getRandomNumber(100);
		String billingAdress = eLib.getDataFromExcel("Sales Order", 7, 5);
		String shippingAdress = eLib.getDataFromExcel("Sales Order", 7, 6);
		String productName = eLib.getDataFromExcel("Sales Order", 7, 7) + jLib.getRandomNumber(1000);
		String orgLink = eLib.getDataFromExcel("Sales Order", 7, 8);
		String orderLink = eLib.getDataFromExcel("Sales Order", 7, 9);
		String productLink = eLib.getDataFromExcel("Sales Order", 7, 10);
		String quantity = eLib.getDataFromExcel("Sales Order", 7, 11);

		// create organization
		HomePage hp = new HomePage(driver, wLib);
		hp.getOrganizationsLink();
		OrganizationsPage op = new OrganizationsPage(driver);
		op.getCreateOrgImg();
		CreatingNewOrganizationPage cnop = new CreatingNewOrganizationPage(driver, wLib);
		cnop.createOrganizations(orgName);
		Thread.sleep(2000);

		OrganizationInfoPage oip = new OrganizationInfoPage(driver);
		oip.clickHomeIcon();
		hp = new HomePage(driver, wLib);
		hp.getProductsLink();
//		oip.clickOnProductLink();

		ProductsPage pp = new ProductsPage(driver, wLib);
		pp.clickOnCreateProduct();
		CreatingNewProductpage cnpp = new CreatingNewProductpage(driver, wLib);
		cnpp.createProduct(productName);

		// create sales order
		hp = new HomePage(driver, wLib);
		WebElement more = hp.getMoreLink();
		wLib.moveToElementMouseAction(driver, more);
		hp.getSalesOrderLink();

		SalesOrderPage sop = new SalesOrderPage(driver);
		sop.clickOnCreateSalesOrderIcon();
		CreatingNewSalesOrderPage cnso = new CreatingNewSalesOrderPage(driver);
		cnso.getSubjectTF(subject);

		WebElement statusDropdown = cnso.clickOnStatusDD();
		wLib.selectByVisibleText(statusDropdown, status);

		cnso.clickOnOrgNameIcon();
		wLib.switchToNewBrowserBasedOnURL(driver, orgLink);
		op.serachOrgName(orgName);
		driver.findElement(By.xpath("//a[text()='" + orgName + "']")).click();
		wLib.AcceptAlertPopUp(driver);
		wLib.switchToNewBrowserBasedOnURL(driver, orderLink);

		cnso.getAdressTF(billingAdress, shippingAdress);

		cnso.clickOnProductNameIcon();
		wLib.switchToNewBrowserBasedOnURL(driver, productLink);
		pp.searchProduct(productName);
		driver.findElement(By.xpath("//a[text()='" + productName + "']")).click();
		wLib.switchToNewBrowserBasedOnURL(driver, orderLink);

		cnso.getQuantityTF(quantity);
		cnso.getSaveButton();

		// verify
		SalesOrderInfoPage soip = new SalesOrderInfoPage(driver, wLib);
		String headerText = soip.getHeaderInfo();
        Assert.assertTrue(headerText.contains(subject),subject + "  Sales order header is not verified==Fail");
        Reporter.log(subject + "Sales order header is not verified==Pass",true);	
			
		String actSubject = soip.getSubjectName();
		actSubject=actSubject.trim();
		Assert.assertEquals(actSubject, subject,subject + " Sales order is not created==Fail");
		Reporter.log(subject + " Sales order is created==Pass",true);
	
	}

}
