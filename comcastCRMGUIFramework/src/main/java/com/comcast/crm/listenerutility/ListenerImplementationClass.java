package com.comcast.crm.listenerutility;

import java.io.File;
import java.io.IOException;
import java.util.Date;
import java.util.logging.FileHandler;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.comcast.crm.basetest.BaseClassTest;
import com.comcast.crm.generic.webdriverutility.UtilityClassObject;

public class ListenerImplementationClass implements ITestListener, ISuiteListener {

	public static ExtentReports report;
	public static ExtentTest test;

	@Override
	public void onStart(ISuite suite) {
		System.out.println("Report Configuration");

		ExtentSparkReporter spark = new ExtentSparkReporter("./Advanced_Report/sceenshotreport.html");
		spark.config().setDocumentTitle("CRM Suite Reort");
		spark.config().setReportName("CRM report");
		spark.config().setTheme(Theme.DARK);

		report = new ExtentReports();
		report.attachReporter(spark);
		report.setSystemInfo("OS", "windows");
		report.setSystemInfo("Broweser", "chrome");
	}

	@Override
	public void onFinish(ISuite suite) {
		System.out.println("Report Backup");

		report.flush();
	}

	@Override
	public void onTestStart(ITestResult result) {
		String methodName = result.getMethod().getMethodName();
		System.out.println("Method name" + methodName);
		test = report.createTest(methodName);
		UtilityClassObject.setTest(test);
		test.log(Status.INFO,methodName+"Method started"); 
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		String methodName = result.getMethod().getMethodName();
		System.out.println(methodName + "===End");

	}

	@Override
	public void onTestFailure(ITestResult result) {
		String testName = result.getMethod().getMethodName();
		TakesScreenshot ts = (TakesScreenshot)UtilityClassObject.driver;
		/*
		 * File src = ts.getScreenshotAs(OutputType.FILE); String date = new
		 * Date().toString().replace(":", "_").replace(" ", "_"); File dest = new
		 * File("./Screenshot/" + testName +"_"+ date + ".png"); try {
		 * FileUtils.copyFile(src, dest); } catch (IOException e) {
		 * 
		 * }
		 * 
		 * }
		 */
		String filepath = ts.getScreenshotAs(OutputType.BASE64);

		test.addScreenCaptureFromBase64String(filepath,"ErrorScreen");

	}

}
