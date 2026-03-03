package com.abhishek.tour_management_api.dto;

import lombok.Data;

@Data
public class LoginResponse {

  private String message;

  private String jwtToken;
}
