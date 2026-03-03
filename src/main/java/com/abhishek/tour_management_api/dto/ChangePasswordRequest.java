package com.abhishek.tour_management_api.dto;

import lombok.Data;

@Data
public class ChangePasswordRequest {

    private String username;

    private String oldPassword;

    private String newPassword;

}
