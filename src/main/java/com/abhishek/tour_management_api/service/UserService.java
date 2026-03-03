package com.abhishek.tour_management_api.service;

import com.abhishek.tour_management_api.dto.*;
import java.util.List;

public interface UserService {

  public String signUp(SignUpRequest signUpRequest);

  public LoginResponse login(LoginRequest loginRequest);

  public UserSearchResponse getUserByEmail(String email);

  public UserSearchResponse updateUser(UpdateUserRequest updateUserRequest);

  public List<UserSearchResponse> getAllUsers();

  public String updatePassword(ChangePasswordRequest changePasswordRequest);
}
