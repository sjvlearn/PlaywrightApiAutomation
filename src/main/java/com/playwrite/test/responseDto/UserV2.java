package com.playwrite.test.responseDto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class UserV2 {
    public int id;
    public String name;
    public String email;
    public String status;
    public String gender;
}
