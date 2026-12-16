package com.playwrite.test.responseDto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class UserV3 {
    public String id;
    public String name;
    public String email;
    public String status;
    @JsonProperty("created_at")
    public String createdAt;
    @JsonProperty("read_only")
    public boolean readOnly;
    @JsonProperty("updated_at")
    public String updatedAt;

}
