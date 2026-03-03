package com.abhishek.tour_management_api.service;

import static com.abhishek.tour_management_api.mapper.TourManagementMapper.getUser;

import com.abhishek.tour_management_api.dto.*;
import com.abhishek.tour_management_api.entity.User;
import com.abhishek.tour_management_api.exception.error.UserNotFoundException;
import com.abhishek.tour_management_api.mapper.TourManagementMapper;
import com.abhishek.tour_management_api.respository.UserRepository;
import io.micrometer.common.util.StringUtils;
import jakarta.transaction.Transactional;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {

  @Autowired UserRepository userRepository;

  @Autowired PasswordEncoder passwordEncoder;

  @Override
  public String signUp(SignUpRequest signUpRequest) {
    User user = getUser(signUpRequest);
    user.setPassword(passwordEncoder.encode(user.getPassword()));
    userRepository.save(user);
    return "User signed up successfully!";
  }

  @Override
  public String login(LoginRequest loginRequest) {
    User user =
        userRepository
            .findByUsername(loginRequest.getUsername())
            .orElseThrow(
                () -> new UserNotFoundException("User does not exist. Please sign up first."));
    if (passwordEncoder.matches(loginRequest.getPassword(), user.getPassword())) {
      return "Login successful. Welcome " + user.getFirstName() + " " + user.getLastName() + "!";
    } else {
      return "Invalid credentials, please try again.";
    }
  }

  public User getUserByEmail(String email) {
    return userRepository.findByEmail(email).orElse(null);
  }

  @Override
  @Transactional
  public User updateUser(UpdateUserRequest updateUserRequest) {
    User user =
        userRepository
            .findByEmail(updateUserRequest.getEmail())
            .orElseThrow(
                () ->
                    new UserNotFoundException(
                        "No User found with email: " + updateUserRequest.getEmail()));
    if (StringUtils.isNotBlank(updateUserRequest.getFirstName()))
      user.setFirstName((updateUserRequest.getFirstName()));
    if (StringUtils.isNotBlank(updateUserRequest.getLastName()))
      user.setLastName(updateUserRequest.getLastName());
    if (StringUtils.isNotBlank(updateUserRequest.getGender()))
      user.setGender(updateUserRequest.getGender());
    userRepository.save(user);
    return user;
  }

  @Override
  public List<UserSearchResponse> getAllUsers() {
    List<User> users = userRepository.findAll();
    if (users.isEmpty()) throw new UserNotFoundException("No users found in the database.");
    return TourManagementMapper.mapUsers(users);
  }

  @Override
  public String updatePassword(ChangePasswordRequest changePasswordRequest) {
    User user =
        userRepository
            .findByUsername(changePasswordRequest.getUsername())
            .orElseThrow(() -> new UserNotFoundException("Invalid Credentials."));
    if (!passwordEncoder.matches(changePasswordRequest.getOldPassword(), user.getPassword()))
      return "Invalid credentials.";
    if(changePasswordRequest.getOldPassword().equals(changePasswordRequest.getNewPassword()))
        return "Your new password cannot be the same as your old password. Please choose a different password.";
    user.setPassword(passwordEncoder.encode(changePasswordRequest.getNewPassword()));
    userRepository.save(user);
    return "Password updated successfully, " + user.getFirstName() + ".";
  }
}
