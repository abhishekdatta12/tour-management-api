package com.abhishek.tour_management_api.service;

import com.abhishek.tour_management_api.dto.*;
import com.abhishek.tour_management_api.entity.User;
import java.util.List;

public interface UserService {

  public String signUp(SignUpRequest signUpRequest);

  public String login(LoginRequest loginRequest);

  public User getUserByEmail(String email);

  public User updateUser(UpdateUserRequest updateUserRequest);

  public List<UserSearchResponse> getAllUsers();

  public String updatePassword(ChangePasswordRequest changePasswordRequest);
}
