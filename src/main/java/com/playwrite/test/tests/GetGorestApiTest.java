package com.playwrite.test.tests;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.microsoft.playwright.APIRequest;
import com.microsoft.playwright.APIRequestContext;
import com.microsoft.playwright.APIResponse;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.RequestOptions;
import com.playwrite.test.base.BaseTest;
import com.playwrite.test.responseDto.User;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.io.IOException;
import java.util.List;
import java.util.Map;

public class GetGorestApiTest extends BaseTest {

    @Test(groups = {"smoke", "regression"})
    public void getGorestTest() throws IOException {
        APIResponse apiResponse = apiRequestContext.get("https://gorest.co.in/public/v2/users");
        int statusCode = apiResponse.status();
        System.out.println("Response Status code :: " + statusCode);
        System.out.println("Response Status test :: " + apiResponse.statusText());
        Assert.assertEquals(statusCode, 200);
        Assert.assertTrue(apiResponse.ok());
        Assert.assertEquals(apiResponse.statusText(), "OK");

        ObjectMapper objectMapper = new ObjectMapper();
        JsonNode jsonNode = objectMapper.readTree(apiResponse.body());
        String prettyJsonResponse = jsonNode.toPrettyString();
        System.out.println("------print url--------");
        System.out.println(apiResponse.url());
        System.out.println("------print response body--------");
        System.out.println(prettyJsonResponse);

        System.out.println("------print response headers--------");
        Map<String, String> responseHeaders = apiResponse.headers();
        System.out.println(responseHeaders);

        Assert.assertEquals(responseHeaders.get("content-type"), "application/json; charset=utf-8");
    }

    @Test(groups = {"regression"})
    public void getGorestSpecificUserTest() throws IOException {
        APIResponse apiResponse = apiRequestContext.get("https://gorest.co.in/public/v2/users",
                    RequestOptions.create()
                            .setQueryParam("gender", "male")
                            .setQueryParam("status", "inactive")
                );

        Assert.assertTrue(apiResponse.ok());

        System.out.println("------print url--------");
        System.out.println(apiResponse.url());

        System.out.println("------print response body--------");
        System.out.println(apiResponse.text());

        System.out.println("------print response headers--------");
        Map<String, String> responseHeaders = apiResponse.headers();
        System.out.println(responseHeaders);

        Assert.assertEquals(responseHeaders.get("content-type"), "application/json; charset=utf-8");
    }

    @Test(groups = {"regression"})
    public void storeResponseInPojo() throws IOException {
        APIResponse apiResponse = apiRequestContext.get("https://gorest.co.in/public/v2/users");
        int statusCode = apiResponse.status();
        System.out.println("Response Status code :: " + statusCode);
        System.out.println("Response Status test :: " + apiResponse.statusText());
        Assert.assertEquals(statusCode, 200);
        Assert.assertTrue(apiResponse.ok());
        Assert.assertEquals(apiResponse.statusText(), "OK");

        System.out.println("------print url--------");
        System.out.println(apiResponse.url());

        System.out.println("------print response body--------");
        ObjectMapper objectMapper = new ObjectMapper();

        List<User> users = objectMapper.readValue(
                apiResponse.body(),
                new TypeReference<List<User>>() {}
        );
        System.out.println(users.toString());
        System.out.println("name" + users.get(0).name);

        // validate all the returned users have active status
        for(User user : users){
            Assert.assertEquals(user.status, "active");
        }

        System.out.println("------print response headers--------");
        Map<String, String> responseHeaders = apiResponse.headers();
        System.out.println(responseHeaders);

        Assert.assertEquals(responseHeaders.get("content-type"), "application/json; charset=utf-8");
    }

    @Test(groups = {"regression"})
    public void disposeMethod() throws IOException {
        APIResponse apiResponse = apiRequestContext.get("https://gorest.co.in/public/v2/users");
        System.out.println("------print body--------");
        System.out.println(apiResponse.text());
        apiResponse.dispose();
        System.out.println("------print body after dispose--------");
        System.out.println("Status : " + apiResponse.status());
        try {
            System.out.println(apiResponse.text());
        } catch (Exception e) {
            System.out.println("response body has been disposed :: " + e.getMessage());
        }
    }
}
