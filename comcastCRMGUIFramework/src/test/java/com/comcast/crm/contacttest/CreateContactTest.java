/**
 * test class for contact module

 * @author Pavithra
 * 
 */
package com.comcast.crm.contacttest;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
import java.util.Random;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.locators.RelativeLocator;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.comcast.crm.basetest.BaseClassTest;
import com.comcast.crm.generic.fileUtility.ExcelUtility;
import com.comcast.crm.generic.fileUtility.FileUtility;
import com.comcast.crm.generic.webdriverutility.JavaUtility;
import com.comcast.crm.generic.webdriverutility.UtilityClassObject;
import com.comcast.crm.generic.webdriverutility.WebdriverUtility;
import com.comcast.crm.objectrepositoryutility.ContactInformationPage;
import com.comcast.crm.objectrepositoryutility.ContactsPage;
import com.comcast.crm.objectrepositoryutility.CreatingNewContactPage;
import com.comcast.crm.objectrepositoryutility.CreatingNewOrganizationPage;
import com.comcast.crm.objectrepositoryutility.HomePage;
import com.comcast.crm.objectrepositoryutility.LoginPage;
import com.comcast.crm.objectrepositoryutility.OrganizationInfoPage;
import com.comcast.crm.objectrepositoryutility.OrganizationsPage;

public class CreateContactTest extends BaseClassTest {
     /**
      * Scenario:login==>navigateToContactModule==>createContact==>verify
      * @throws EncryptedDocumentException
      * @throws IOException
      */
	@Test(groups="smoke")
	public void createContact() throws EncryptedDocumentException, IOException {

		// read from excel
		UtilityClassObject.getTest().log(Status.INFO,"Read from excel");
		String FirstName = eLib.getDataFromExcel("Contact", 1, 2);
		String LastName = eLib.getDataFromExcel("Contact", 1, 3) + jLib.getRandomNumber(100);

		UtilityClassObject.getTest().log(Status.INFO,"Navigate to Contact");
		HomePage hp = new HomePage(driver, wLib);
		hp.getContactsLink();

		// click on create contact
		ContactsPage cp = new ContactsPage(driver);
		cp.clickOnCreateContactImg();

		// create contact
		UtilityClassObject.getTest().log(Status.INFO,"Craete Contact");
		CreatingNewContactPage cncp = new CreatingNewContactPage(driver, wLib);
		cncp.createContact(FirstName, LastName);

		// verify
		ContactInformationPage cip = new ContactInformationPage(driver);
		String headerText = cip.getheaderInfo();
		boolean verify = headerText.contains(FirstName) || headerText.contains(LastName);
		Assert.assertTrue(verify, "Contact is not created==Fail");
		Reporter.log("Contact is created==Pass");

	}
	/**
	 * Scenario:login==>navigateToContactModule==>createContactWithOrganization==>verify
	 * @throws EncryptedDocumentException
	 * @throws IOException
	 */
	@Test(groups="regression")
	public void CreateContactWithOrganization() throws EncryptedDocumentException, IOException {

		// read from excel
		String OrgName = eLib.getDataFromExcel("Contact", 4, 4) + jLib.getRandomNumber(100);
		String FirstName = eLib.getDataFromExcel("Contact", 4, 2);
		String LastName = eLib.getDataFromExcel("Contact", 4, 3) + jLib.getRandomNumber(100);
		String orgUrl = eLib.getDataFromExcel("Contact", 4, 5);
		String contactUrl = eLib.getDataFromExcel("Contact", 4, 6);

		// create organization
		HomePage hp = new HomePage(driver, wLib);
		hp.getOrganizationsLink();

		OrganizationsPage op = new OrganizationsPage(driver);
		op.getCreateOrgImg();

		CreatingNewOrganizationPage cnop = new CreatingNewOrganizationPage(driver, wLib);
		cnop.createOrganizations(OrgName);

		// verify
		OrganizationInfoPage oip = new OrganizationInfoPage(driver);
		String actOrgName1 = oip.getOrgName();
		actOrgName1 = actOrgName1.trim();
		
		Assert.assertEquals(actOrgName1, OrgName,"Organization is not created==Fail");
		Reporter.log("Organization is created==Pass");
		
		// create contact with org
		hp.getContactsLink();

		ContactsPage cp = new ContactsPage(driver);
		cp.clickOnCreateContactImg();

		CreatingNewContactPage cncp = new CreatingNewContactPage(driver, wLib);
		cncp.enterContactDetails(FirstName, LastName);

		wLib.switchToNewBrowserBasedOnURL(driver, orgUrl);
		op.serachOrgName(OrgName);
		driver.findElement(By.xpath("//a[text()='" + OrgName + "']")).click();
		wLib.switchToNewBrowserBasedOnURL(driver, contactUrl);

		cncp.saveButton();

		// verify
		ContactInformationPage cip = new ContactInformationPage(driver);
		String actOrgName2 = cip.getOrgName();
		actOrgName2 = actOrgName2.trim();
		
		Assert.assertEquals(actOrgName2, OrgName,OrgName +"is not integrated==Fail");
		Reporter.log(OrgName + " is integrated ==Pass",true);

	}
	/**
	 * Scenario:login==>navigateToContactModule==>createContactWithSupportDate==>verify
	 * @throws IOException
	 * @throws InterruptedException
	 */

	@Test(groups="regression")
	public void createContactWithSupportDateTest() throws IOException, InterruptedException {

		// read from excel
		String FirstName = eLib.getDataFromExcel("Contact", 4, 2);
		String LastName = eLib.getDataFromExcel("Contact", 4, 3) + jLib.getRandomNumber(100);

		// click on contact link
		HomePage hp = new HomePage(driver, wLib);
		hp.getContactsLink();

		// click on create contact
		ContactsPage cp = new ContactsPage(driver);
		cp.clickOnCreateContactImg();

		// create contact with support date
		CreatingNewContactPage cncp = new CreatingNewContactPage(driver, wLib);
		cncp.createContactWithSupportDate(FirstName, LastName);

		String startDate = jLib.getDateYYYYMMDD();
		String endDate = jLib.getRequiredYear();
		cncp.enterSupportDate(startDate, endDate);

		cncp.saveButton();

		// verify
		ContactInformationPage cip = new ContactInformationPage(driver);
		String actStartDate = cip.getStartDate().trim();
		String actEndDate = cip.getEndDate().trim();

		Assert.assertEquals(actStartDate, startDate, "Contact not created with satrt date==Fail");
		Reporter.log("Contact is created with satrt date==Pass");

		Assert.assertEquals(actEndDate, endDate, "Contact is  not created with end date==Fail");
		Reporter.log("Contact is created with end date==Pass");
	}


}
