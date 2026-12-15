package com.comcast.hrm.RetryListener;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class RetryAnalyserImp implements IRetryAnalyzer{
	
	@Override
	public boolean retry(ITestResult result) {
		
		int start=0;
		int limit=3;
		while(start<=limit) {
			start++;
			result.getThrowable();
			return true;
		}
		
		return false;
	}
}
