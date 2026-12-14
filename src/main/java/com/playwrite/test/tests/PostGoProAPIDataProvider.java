package com.playwrite.test.tests;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.github.javafaker.Faker;
import com.microsoft.playwright.APIRequest;
import com.microsoft.playwright.APIRequestContext;
import com.microsoft.playwright.APIResponse;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.RequestOptions;
import com.playwrite.test.base.BaseTest;
import com.playwrite.test.requestDto.CreateUserRequestDto;
import com.playwrite.test.responseDto.CreateUserResponse;
import com.playwrite.test.util.SchemaValidator;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.io.IOException;

public class PostGoProAPIDataProvider extends BaseTest {

    @DataProvider(name = "userData")
    public Object[][] getUserData() {
        return new Object[][]{
            {new CreateUserRequestDto("amit005@gmail.com", "Amit")},
            {new CreateUserRequestDto("sanjeev005@gmail.com", "Sanjeev")}
        };
    }

    @Test(groups = {"regression"}, dataProvider = "userData")
    public void createUserUsingDataProvider(CreateUserRequestDto createUserRequestDto) throws IOException {
        try {
            System.out.println("-------print request dto---------");
            System.out.println("Request DTO :: " + createUserRequestDto);
            test.info("REQUEST :: " + createUserRequestDto);
            APIResponse response = apiRequestContext.post("/public/v3/users", RequestOptions.create()
                    .setHeader("Content-Type", "application/json")
                    .setHeader("Authorization", "Bearer gorest_trHKZk49a1mfQ65giGKZuCsR404VTcJeYAuAaRpxqed0P1BtL")
                    .setData(createUserRequestDto)
            );
            test.info("RESPONSE :: " + response.text());
            test.info("RESPONSE CODE:: " + response.status());
            Assert.assertEquals(response.status(), 201, "Expected 201 http code!!");

            ObjectMapper mapper = new ObjectMapper();
            CreateUserResponse createUserResponse = mapper.readValue(response.body(), CreateUserResponse.class);
            System.out.println("-----PRINT RESONSE VIA MAPPER---------");
            System.out.println("RESPONSE :: " + createUserResponse);
            test.info("Response Code :: " + response.status());
            test.info("Response :: " + createUserResponse);

            // Schema validation
            SchemaValidator.validate(
                    response.text(),
                    "user-schema.json"
            );
        } catch (Exception e) {
            test.info("Test failure :: " + e.getMessage());
        }
        test.info("Test Passed!!");

    }

}
