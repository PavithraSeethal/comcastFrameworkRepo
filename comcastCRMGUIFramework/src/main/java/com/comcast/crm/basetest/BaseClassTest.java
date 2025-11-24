package com.comcast.crm.basetest;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Parameters;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.comcast.crm.generic.fileUtility.ExcelUtility;
import com.comcast.crm.generic.fileUtility.FileUtility;
import com.comcast.crm.generic.webdriverutility.JavaUtility;
import com.comcast.crm.generic.webdriverutility.WebdriverUtility;
import com.comcast.crm.objectrepositoryutility.HomePage;
import com.comcast.crm.objectrepositoryutility.LoginPage;

public class BaseClassTest {
	
	public WebDriver driver = null;
	public static WebDriver sdriver=null;
	public FileUtility fLib = new FileUtility();
	public ExcelUtility eLib = new ExcelUtility();
	public JavaUtility jLib = new JavaUtility();
	public WebdriverUtility wLib = new WebdriverUtility();
	
	public String USERNAME;
	public String PASSWORD;
	public String BROWSER;
	public String URL;
	public  ExtentReports report;
	
@BeforeSuite
public void connectToDB() {
	System.out.println("Connect DB");
	
}

//@Parameters("BROWSER")
@BeforeClass(groups = {"smoke","regression"})
public void launchBrowser() throws IOException {
	//BROWSER = browser;
	BROWSER = fLib.getDataFromPropertiesFile("browser");
	URL = fLib.getDataFromPropertiesFile("url");
	USERNAME = fLib.getDataFromPropertiesFile("username");
    PASSWORD = fLib.getDataFromPropertiesFile("password");
	
	
	if (BROWSER.equals("chrome")) {
		driver = new ChromeDriver();
	} else if (BROWSER.equals("firefox")) {
		driver = new FirefoxDriver();
	} else {
		driver = new ChromeDriver();
	}
	sdriver=driver;
	
	wLib.maximizeWindow(driver);
	wLib.waitForPageTOLoad(driver);
	driver.get(URL);
	
}


@BeforeMethod(groups = {"smoke","regression"})
public void loginToApp() {
	LoginPage lp = new LoginPage(driver);
	lp.loginToApp(USERNAME, PASSWORD);
}

@AfterMethod
public void logoutBrowser() {
      HomePage hp=new HomePage(driver, wLib);
      hp.clickOnSignOut();
     
}

@AfterClass
public void closeBrowser() {
	driver.quit();
}

@AfterSuite
public void closeDataBase()
{
	System.out.println("Close the DataBase");

}
	
	
}
