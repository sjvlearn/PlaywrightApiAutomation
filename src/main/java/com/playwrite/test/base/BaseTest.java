package com.playwrite.test.base;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.github.javafaker.Faker;
import com.microsoft.playwright.APIRequest;
import com.microsoft.playwright.APIRequestContext;
import com.microsoft.playwright.Playwright;
import com.playwrite.test.config.ExtentManager;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;


import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

public class BaseTest {

    protected Playwright playwright;
    protected APIRequest apiRequest;
    protected APIRequestContext apiRequestContext;
    protected Faker faker;
    protected ExtentReports extent;
    protected ExtentTest test;

    @BeforeMethod(alwaysRun = true)
    public void beforeMethod(Method method) {
        extent = ExtentManager.getInstance();
        test = extent.createTest(method.getName() + " :: " + Thread.currentThread().threadId());
        System.out.println(System.identityHashCode(test));
        playwright = Playwright.create();
        apiRequest = playwright.request();
        Map<String, String> headers = new HashMap<>();
        headers.put("Auth", "Bearer 123456");
        apiRequestContext = apiRequest.newContext(new APIRequest.NewContextOptions().setBaseURL("https://gorest.co.in").setExtraHTTPHeaders(headers));
        faker = new Faker();
    }

    @AfterMethod(alwaysRun = true)
    public void teardown(ITestResult result) {
        try {

            if (result.isSuccess()) {
                test.pass("Test Passed!!");
            } else if (result.getStatus() == ITestResult.SKIP) {
                test.skip("Test Skipped!!");
            } else {
                Throwable error = result.getThrowable();
                if (error instanceof AssertionError) {
                    test.fail("Test Failed :: " + error.getMessage());
                } else {
                    test.fail("Test Failed :: " + (error == null ? "Unknown Error" : error.getMessage()));
                }
            }
        } catch (Exception e) {

        }
        extent.flush();
        apiRequestContext.dispose();
        playwright.close();
    }

    @AfterSuite
    public void afterSuite() {
//        extent.flush();
        System.out.println(this.getClass().getSimpleName() + "::"+ Thread.currentThread().threadId());
    }
}
