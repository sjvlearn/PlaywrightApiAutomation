package com.playwrite.test.tests;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.microsoft.playwright.*;
import com.microsoft.playwright.options.RequestOptions;
import com.playwrite.test.base.BaseTest;
import com.playwrite.test.requestDto.CreateUserRequestDto;
import com.playwrite.test.responseDto.CreateUserResponse;
import com.playwrite.test.util.SchemaValidator;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class PostGoProAPITest extends BaseTest {

    @Test(groups = {"smoke", "regression"})
    public void postGoProAPITest() throws IOException {

        String email = faker.name().firstName() + "_" + faker.name().lastName() + "@gmail.com";
        System.out.println("Email: " + email);

        CreateUserRequestDto createUserRequestDto = new CreateUserRequestDto(email, faker.name().fullName());
        System.out.println("-------print request dto---------");
        System.out.println("Request DTO :: " + createUserRequestDto);

        APIResponse response = apiRequestContext.post("https://gorest.co.in/public/v3/users", RequestOptions.create()
                .setHeader("Content-Type", "application/json")
                .setHeader("Authorization", "Bearer gorest_trHKZk49a1mfQ65giGKZuCsR404VTcJeYAuAaRpxqed0P1BtL")
                .setData(createUserRequestDto)
        );


        Assert.assertEquals(response.status(), 201);
        ObjectMapper mapper = new ObjectMapper();

        CreateUserResponse createUserResponse = mapper.readValue(response.body(), CreateUserResponse.class);
        System.out.println("-----PRINT RESONSE VIA MAPPER---------");
        System.out.println("RESPONSE :: " + createUserResponse);

        System.out.println("---------Print Response----------");
        System.out.println(response.text());
        JsonNode node = mapper.readTree(response.body());
        System.out.println("RESPONSE STRING :: " + node.toPrettyString());
    }

    @Test(groups = {"regression"})
    public void schemaValidator() throws IOException {
        String email = faker.name().firstName() + "_" + faker.name().lastName() + "@gmail.com";
        System.out.println("Email: " + email);

        Map<String, Object> requestBody = new HashMap<String, Object>();
        requestBody.put("name", faker.name().fullName());
        requestBody.put("email", email);

        CreateUserRequestDto createUserRequestDto = new CreateUserRequestDto(email, faker.name().fullName());
        System.out.println("-------print request dto---------");
        System.out.println("Request DTO :: " + createUserRequestDto);

        System.out.println("----print request body----");
        System.out.println(requestBody);
        APIResponse response = apiRequestContext.post("https://gorest.co.in/public/v3/users", RequestOptions.create()
                .setHeader("Content-Type", "application/json")
                .setHeader("Authorization", "Bearer gorest_trHKZk49a1mfQ65giGKZuCsR404VTcJeYAuAaRpxqed0P1BtL")
                .setData(requestBody)
        );

        Assert.assertEquals(response.status(), 201);

        ObjectMapper mapper = new ObjectMapper();

        CreateUserResponse createUserResponse = mapper.readValue(response.body(), CreateUserResponse.class);

        System.out.println("-----PRINT RESONSE VIA MAPPER---------");
        System.out.println("Email :: " + createUserResponse.getEmail());
        System.out.println("RESPONSE :: " + createUserResponse);


        System.out.println("---------Print Response----------");
        System.out.println(response.text());
        JsonNode node = mapper.readTree(response.body());
        System.out.println("RESPONSE STRING :: " + node.toPrettyString());

        // Schema validation
        SchemaValidator.validate(
                response.text(),
                "user-schema.json"
        );
    }
}
