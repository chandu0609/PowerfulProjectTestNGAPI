package com.qa.utils;

import org.apache.logging.log4j.Logger;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.qa.utils.LoggerHelper;
import com.qa.utils.TestListener;

public class TestListener implements ITestListener {

	protected Logger log = LoggerHelper.getLogger(TestListener.class);
	
	public void onTestStart(ITestResult result) {
		log.info("Test Method Started " + result.getName());
	}

	
	public void onTestSuccess(ITestResult result) {
		log.info("Test Method Success " + result.getName());
	}

	public void onTestFailure(ITestResult result) {
		log.info("Test Method Failure " + result.getName());
	}

	
	public void onTestSkipped(ITestResult result) {
		log.info("Test Method Skipped " + result.getName());
	}

}
