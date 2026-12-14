package com.playwrite.test.responseDto;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
public class User {
    public int id;
    public String name;
    public String email;
    public String gender;
    public String status;
}
