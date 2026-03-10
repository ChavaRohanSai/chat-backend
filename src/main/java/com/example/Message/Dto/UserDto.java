package com.example.Message.Dto;

import lombok.Getter;
import lombok.Setter;

//import jakarta.validation.constraints.Email;
@Getter
@Setter
public class UserDto {
//    @Email(message="Email Format Is Not Correct")
//    @NotBlank(message="Email Cannot Be Blank")
    private String email;
//    @NotBlank(message="Password Cannot Be Blank")
    private String password;
}
