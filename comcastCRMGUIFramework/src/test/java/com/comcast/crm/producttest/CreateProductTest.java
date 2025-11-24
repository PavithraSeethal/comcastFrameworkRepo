/**
 * test class for product module

 * @author Pavithra
 * 
 */

package com.comcast.crm.producttest;

import java.io.IOException;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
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
import com.comcast.crm.objectrepositoryutility.CreatingNewProductpage;
import com.comcast.crm.objectrepositoryutility.CreatingNewVendorsPage;
import com.comcast.crm.objectrepositoryutility.HomePage;
import com.comcast.crm.objectrepositoryutility.LoginPage;
import com.comcast.crm.objectrepositoryutility.ProductsInformationPage;
import com.comcast.crm.objectrepositoryutility.ProductsPage;
import com.comcast.crm.objectrepositoryutility.VendorsPage;
/**
 * Scenario:login==>navigateToProductModule==>createEditDeleteProductTest==>verify
 */
public class CreateProductTest extends BaseClassTest {
	@Test(groups="smoke")
	public void createEditDeleteProductTest() throws EncryptedDocumentException, IOException {

		String productName = eLib.getDataFromExcel("Product", 1, 2) + jLib.getRandomNumber(100);
		String newProductName = eLib.getDataFromExcel("Product", 1, 3) + jLib.getRandomNumber(100);
		String searchFilter = eLib.getDataFromExcel("Product", 1, 4);

		// click on products module
		HomePage hp = new HomePage(driver, wLib);
		hp.getProductsLink();

		// create product
		ProductsPage pp = new ProductsPage(driver, wLib);
		pp.clickOnCreateProduct();
		CreatingNewProductpage cnpp = new CreatingNewProductpage(driver, wLib);
		cnpp.createProduct(productName);

		ProductsInformationPage pip = new ProductsInformationPage(driver, wLib);
		String actProductName = pip.getProductName();
		actProductName = actProductName.trim();
		Assert.assertEquals(actProductName, productName,"Product is not created==Fail");
		Reporter.log("Product is created==Pass",true);

		// edit Product
		pip.clickOnEdit();
		pip.editProductName(newProductName);
		String actEditProductName = pip.getProductName();
		actEditProductName = actEditProductName.trim();
		Assert.assertEquals(actEditProductName, newProductName, productName +" edited not to "+ newProductName);
		Reporter.log(productName +" edited to "+ newProductName,true);
		
		// delete product
		hp.getProductsLink();
		pp.deleteProduct(searchFilter, newProductName);
		System.out.println(newProductName + " Product is deleted");
	}
	
	/**
	 *  Scenario:login==>navigateToProductModule==>createProductWithCategoryDuplicateProductTest==>verify
	 * @throws EncryptedDocumentException
	 * @throws IOException
	 */
	@Test

	public void createProductWithCategoryDuplicateProductTest() throws EncryptedDocumentException, IOException {
		String productName = eLib.getDataFromExcel("Product", 4, 2) + jLib.getRandomNumber(100);
		String duplicateProductName = eLib.getDataFromExcel("Product", 4, 3) + jLib.getRandomNumber(100);
		String categoryName = eLib.getDataFromExcel("Product", 4, 4);
		String searchFilter = eLib.getDataFromExcel("Product", 1, 4);

		HomePage hp = new HomePage(driver, wLib);
		hp.getProductsLink();

		// create product
		ProductsPage pp = new ProductsPage(driver, wLib);
		pp.clickOnCreateProduct();
		CreatingNewProductpage cnpp = new CreatingNewProductpage(driver, wLib);
		cnpp.createProductWithCategory(productName, categoryName);

		ProductsInformationPage pip = new ProductsInformationPage(driver, wLib);
		String actProductName = pip.getProductName();
		actProductName = actProductName.trim();
		Assert.assertEquals(actProductName, productName,productName + " Product is not created");
		Reporter.log(productName + " Product is created",true);
		
		// duplcate
		pip.duplicateProductName(duplicateProductName);
		String actDuplicateProductName = pip.getProductName();
		actDuplicateProductName = actDuplicateProductName.trim();
		Assert.assertEquals(actDuplicateProductName, duplicateProductName,duplicateProductName + " is duplicated product");
		Reporter.log(duplicateProductName + "is duplicated product",true);
		
		//
		hp.getProductsLink();
		pp.deleteProduct(searchFilter, productName);
		System.out.println(productName + " Product is deleted");
	}
	
/**
 * Scenario:login==>navigateToProductModule==>createProductWithImageTest==>verify
 * @throws EncryptedDocumentException
 * @throws IOException
 */
	@Test
	public void createProductWithImageTest() throws EncryptedDocumentException, IOException {

		// productName read from excel
		String productName = eLib.getDataFromExcel("Product", 7, 2) + jLib.getRandomNumber(100);
		String categoryName = eLib.getDataFromExcel("Product", 7, 3);
		String imageName = eLib.getDataFromExcel("Product", 7, 4);
		String imagePath = eLib.getDataFromExcel("Product", 7, 5);
		String vendorsName = eLib.getDataFromExcel("Product", 7, 6) + jLib.getRandomNumber(100);
		String vendorsUrl = eLib.getDataFromExcel("Product", 7, 7);
		String productsUrl = eLib.getDataFromExcel("Product", 7, 8);

		// create vendors
		HomePage hp = new HomePage(driver, wLib);
		WebElement more = hp.getMoreLink();
		wLib.moveToElementMouseAction(driver, more);
		hp.getVendorsLink();
		VendorsPage vp = new VendorsPage(driver);
		vp.clickOnCreateVendors();
		CreatingNewVendorsPage cvnp = new CreatingNewVendorsPage(driver);
		cvnp.getVendorsNameTF(vendorsName);
		cvnp.getSaveButton();

		// create product
		hp.getProductsLink();
		ProductsPage pp = new ProductsPage(driver, wLib);
		pp.clickOnCreateProduct();
		CreatingNewProductpage cnpp = new CreatingNewProductpage(driver, wLib);
		cnpp.createProductwithImg(productName, imagePath, vendorsUrl, vendorsName, productsUrl);

		ProductsInformationPage pip = new ProductsInformationPage(driver, wLib);
		String actVendorsName = pip.getVendorsName();
		actVendorsName = actVendorsName.trim();
		Assert.assertEquals(actVendorsName, vendorsName,"Product is not created with vendor name" + vendorsName);
        Reporter.log("Product is not created with vendor name " + vendorsName,true);	
      
	}
}
