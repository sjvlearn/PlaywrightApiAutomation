package com.playwrite.test.config;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class RetryAnalyzer implements IRetryAnalyzer {
    private int retryCount = 0;
    private static final int MAX_RETRIES = 2;

    @Override
    public boolean retry(ITestResult result) {
        if (!result.isSuccess() && retryCount < MAX_RETRIES && result.getStatus() != ITestResult.SKIP) {
            retryCount++;
            return true; // Tells TestNG to re-run the test
        }
        return false;
    }
}
