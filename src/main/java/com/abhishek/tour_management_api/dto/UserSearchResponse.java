package com.abhishek.tour_management_api.dto;

import lombok.Data;

@Data
public class UserSearchResponse {

  private String firstName;

  private String lastName;

  private String email;

  private String gender;
}
