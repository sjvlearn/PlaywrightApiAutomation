package com.playwrite.test.listeners;

import com.microsoft.playwright.APIResponse;
import com.playwrite.test.util.HealingManager;
import com.playwrite.test.util.HealingManagerFactory;
import com.playwrite.test.util.SchemaLoader;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class HealingListener
        implements ITestListener {

    @Override
    public void onTestFailure(
            ITestResult result) {

        String testName =
                result.getName();

        Throwable error =
                result.getThrowable();

        System.out.println(
                "Test failed: " + testName);

        System.out.println(
                "Failure: " + error);

        APIResponse response =
                (APIResponse) result.getAttribute("apiResponse");

        String expectedSchema =
                (String) result.getAttribute("expectedSchema");

        HealingManager healingManager = HealingManagerFactory.getInstance();
        healingManager.handleFailure(response.status(), SchemaLoader.loadSchema("user-schema.json"), response.text(), error.getMessage());

        // 1. Capture request/response context
        // 2. Classify failure
        // 3. Invoke HealingManager
        // 4. Generate healing report
        // 5. Preserve original test result
    }
}
