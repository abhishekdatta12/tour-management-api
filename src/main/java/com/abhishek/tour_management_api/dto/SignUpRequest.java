package com.abhishek.tour_management_api.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class SignUpRequest {

  private String firstName;

  private String lastName;

  @NotBlank @Email private String email;

  private String gender;

  @NotBlank private String phoneNumber;

  @NotBlank private String userName;

  @NotBlank private String password;
}
