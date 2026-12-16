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
import com.playwrite.test.util.ExcelReader;
import com.playwrite.test.util.SchemaValidator;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.io.IOException;

public class PostGoProAPIDataProviderExcel extends BaseTest {

    @DataProvider(name = "userData")
    public Object[][] getUserData() throws IOException {
        return ExcelReader.readExcel(
                "UserTestData.xlsx",
                "Users"
        );
    }

    @Test(groups = {"regression"}, dataProvider = "userData")
    public void createUserUsingDataProviderExcel(String email, String name) throws IOException {
        CreateUserRequestDto createUserRequestDto = new CreateUserRequestDto(email, name);
        createUserRequestDto.setEmail(System.currentTimeMillis() +Thread.currentThread().threadId() +  createUserRequestDto.getEmail());
        test.info("Request :: " + createUserRequestDto);
        System.out.println("-------print request dto---------");
        System.out.println("Request DTO :: " + createUserRequestDto);
        APIResponse response = apiRequestContext.post("/public/v3/users", RequestOptions.create()
                .setHeader("Content-Type", "application/json")
                .setHeader("Authorization", "Bearer gorest_trHKZk49a1mfQ65giGKZuCsR404VTcJeYAuAaRpxqed0P1BtL")
                .setData(createUserRequestDto)
        );

        Assert.assertEquals(response.status(), 201);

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
    }

}
