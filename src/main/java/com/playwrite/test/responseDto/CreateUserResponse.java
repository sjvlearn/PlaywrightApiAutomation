package com.playwrite.test.responseDto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class CreateUserResponse {
    @JsonProperty("created_at")
    private String createdAt;

    private String email;
    private String id;
    private String name;

    @JsonProperty("read_only")
    private boolean readOnly;

    private String status;

    @JsonProperty("updated_at")
    private String updatedAt;
}
