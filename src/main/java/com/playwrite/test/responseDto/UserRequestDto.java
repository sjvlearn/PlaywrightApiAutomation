package com.playwrite.test.responseDto;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Data
public class UserRequestDto {
    public List<User> users;
}
