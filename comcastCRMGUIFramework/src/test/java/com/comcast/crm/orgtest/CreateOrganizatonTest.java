package com.comcast.crm.orgtest;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.comcast.crm.basetest.BaseClassTest;
import com.comcast.crm.objectrepositoryutility.CreatingNewOrganizationPage;
import com.comcast.crm.objectrepositoryutility.HomePage;
import com.comcast.crm.objectrepositoryutility.OrganizationInfoPage;
import com.comcast.crm.objectrepositoryutility.OrganizationsPage;

public class CreateOrganizatonTest extends BaseClassTest {

	SoftAssert sAssert = new SoftAssert();

	@Test(groups="smoke")
	public void createOrganizatonTest() throws EncryptedDocumentException, IOException, InterruptedException {

		// OrgName read from excel
		String OrgName = eLib.getDataFromExcel("Organization", 1, 2) + jLib.getRandomNumber(10000);

		// click on orglink
		HomePage hp = new HomePage(driver, wLib);
		hp.getOrganizationsLink();

		// click on 'create Organization' img
		OrganizationsPage op = new OrganizationsPage(driver);
		op.getCreateOrgImg();

		// create organization
		CreatingNewOrganizationPage cnop = new CreatingNewOrganizationPage(driver, wLib);
		cnop.createOrganizations(OrgName);

		// verify
		OrganizationInfoPage oip = new OrganizationInfoPage(driver);
		String headerText = oip.getHeaderInfo();
		String actOrgName = oip.getOrgName().trim();

		Assert.assertTrue(headerText.contains(OrgName), "Organization header is not verified==Fail.");
		System.out.println("Organization header is  verified==Pass.");

		Assert.assertEquals(actOrgName, OrgName, "Organization is not created==Fail.");
		Reporter.log("Organization is created==Pass"
				+ "", true);

	}

	@Test()
	public void createOrganizationWithPhoneNumberTest() throws EncryptedDocumentException, IOException {

		// OrgName read from excel
		String OrgName = eLib.getDataFromExcel("Organization", 7, 2) + jLib.getRandomNumber(100);
		String Industry = eLib.getDataFromExcel("Organization", 7, 3);
		String Type = eLib.getDataFromExcel("Organization", 7, 4);
		String phoneNum = eLib.getDataFromExcel("Organization", 7, 5);

		// click on orglink
		HomePage hp = new HomePage(driver, wLib);
		hp.getOrganizationsLink();

		// click on 'create Organization' img
		OrganizationsPage op = new OrganizationsPage(driver);
		op.getCreateOrgImg();

		// create organization with phone number
		CreatingNewOrganizationPage cnop = new CreatingNewOrganizationPage(driver, wLib);
		cnop.createOrganizations(OrgName, Industry, Type, phoneNum);

		// verify
		OrganizationInfoPage oip = new OrganizationInfoPage(driver);
		String actPhoneNum = oip.getPhoneNum().trim();

		sAssert.assertEquals(actPhoneNum, phoneNum, " Phone number is not verified==Fail");
		Reporter.log(" Phone number is verified==Pass",true);

	}

	@Test(dependsOnMethods = "createOrganizatonTest")
	public void createOrganizationWithIndustryTest() throws EncryptedDocumentException, IOException {

		// read from excel
		String OrgName = eLib.getDataFromExcel("Organization", 4, 2) + jLib.getRandomNumber(100);
		String Industry = eLib.getDataFromExcel("Organization", 4, 3);
		String Type = eLib.getDataFromExcel("Organization", 4, 4);

		// click on orglink
		HomePage hp = new HomePage(driver, wLib);
		hp.getOrganizationsLink();

		// click on 'create Organization' img
		OrganizationsPage op = new OrganizationsPage(driver);
		op.getCreateOrgImg();

		// create organization with industry and type
		CreatingNewOrganizationPage cnop = new CreatingNewOrganizationPage(driver, wLib);
		cnop.createOrganizations(OrgName, Industry, Type);

		// verify industry and type
		OrganizationInfoPage oip = new OrganizationInfoPage(driver);
		String actIndustry = oip.getIndustry();
		String actType = oip.getType();

		sAssert.assertEquals(actIndustry, Industry, "Industry dropdown is not verified==Fail");
		Reporter.log("Industry dropdown is verified==Pass",true);

		sAssert.assertEquals(actType, Type, "Type dropdown is not verified==Fail");
		Reporter.log("Type dropdown is verified==Pass",true);

	}
}
