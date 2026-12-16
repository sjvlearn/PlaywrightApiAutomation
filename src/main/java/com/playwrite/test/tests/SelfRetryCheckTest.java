//package com.playwrite.test.tests;
//
//import com.microsoft.playwright.APIResponse;
//import com.playwrite.test.base.BaseTest;
//import com.playwrite.test.util.HealingManager;
//import com.playwrite.test.util.SchemaLoader;
//import org.testng.ITestResult;
//import org.testng.annotations.Test;
//
//import java.io.IOException;
//
//public class SelfRetryCheckTest extends BaseTest {
//
//    @Test(groups = {"smoke", "regression", "selfhealing"})
//    public void selfRetryCheckTest(ITestResult result) throws IOException {
//        //Hit wiremock url
//        APIResponse response = apiRequestContext.get("http://localhost:8080/public/v2/users");
//        System.out.println("Response Status Code  :: " + response.status());
//
//        result.setAttribute("apiResponse", response);
//
//
//    }
//
//
//}
//
