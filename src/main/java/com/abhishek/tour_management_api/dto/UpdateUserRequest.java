package com.abhishek.tour_management_api.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class UpdateUserRequest {

  @NotBlank @Email private String email;

  private String firstName;

  private String lastName;

  private String gender;
}
