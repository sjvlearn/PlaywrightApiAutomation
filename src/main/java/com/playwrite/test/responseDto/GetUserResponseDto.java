package com.playwrite.test.responseDto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.List;

@Data
public class GetUserResponseDto {
    @JsonProperty("data")
    public List<UserV3> users;
    public Meta meta;
}
