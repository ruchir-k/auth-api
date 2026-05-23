package com.ruchir.auth_api.dtos;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

@Getter
@Setter
@Accessors(chain = true)
public class UserDto {
    private Integer id;
    private String fullName;
    private String email;
}
