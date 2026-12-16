package com.playwrite.test.tests;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.microsoft.playwright.APIResponse;
import com.microsoft.playwright.options.RequestOptions;
import com.playwrite.test.base.BaseTest;
import com.playwrite.test.responseDto.GetUserResponseDto;
import com.playwrite.test.responseDto.UserV3;
import org.testng.annotations.Test;

import java.io.IOException;

public class DeleteUserTest extends BaseTest {

    @Test(groups = {"regression"})
    public void deleteUsers() throws IOException {

        // fetch all the id's

        APIResponse fetchUserResponse = apiRequestContext.get("https://gorest.co.in/public/v3/users", RequestOptions.create()
                .setHeader("Authorization", "Bearer gorest_trHKZk49a1mfQ65giGKZuCsR404VTcJeYAuAaRpxqed0P1BtL"));

        ObjectMapper objectMapper = new ObjectMapper();
        GetUserResponseDto getUserResponseDto = objectMapper.readValue(fetchUserResponse.body(), GetUserResponseDto.class);

        System.out.println("response :: " + getUserResponseDto);
        System.out.println("response :: " + getUserResponseDto.getUsers().size());

        for (UserV3 user : getUserResponseDto.getUsers()) {
            System.out.println("Deleting user :: " + user.getName() + user.getId());
            String deleteUserUrl = "https://gorest.co.in/public/v3/users/" + user.getId();
            APIResponse response = apiRequestContext.delete(deleteUserUrl,  RequestOptions.create()
                    .setHeader("Authorization", "Bearer gorest_trHKZk49a1mfQ65giGKZuCsR404VTcJeYAuAaRpxqed0P1BtL"));
            System.out.println("response :: " + response.text());
            System.out.println("response :: " + response.status());
        }



//        apiRequestContext.delete("");


    }
}
