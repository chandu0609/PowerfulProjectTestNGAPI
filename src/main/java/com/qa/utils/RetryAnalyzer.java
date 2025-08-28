package com.qa.utils;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class RetryAnalyzer implements IRetryAnalyzer {

	@Override
	public boolean retry(ITestResult result) {
		int maxTry = 3;
		int currentCount = 0;
		
		if(currentCount < maxTry)
		{
			currentCount++;
			return true;
		}
		return false;
	}

}
