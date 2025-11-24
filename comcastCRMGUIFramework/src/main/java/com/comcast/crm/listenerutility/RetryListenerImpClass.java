package com.comcast.crm.listenerutility;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class RetryListenerImpClass implements IRetryAnalyzer{

	@Override
	public boolean retry(ITestResult result) {
       int count=0;
       int maxCount=5;
       if(count<=maxCount) {
    	   count++;
    	   return true;
       }

		return false;
	}
	

}
