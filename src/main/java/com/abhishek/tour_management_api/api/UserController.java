package com.abhishek.tour_management_api.api;

import com.abhishek.tour_management_api.dto.*;
import com.abhishek.tour_management_api.entity.User;
import com.abhishek.tour_management_api.service.UserService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class UserController {

  @Autowired UserService userService;

  @GetMapping("getUserByEmail")
  public ResponseEntity<User> getUserByEmail(String email) {
    return ResponseEntity.ok().body(userService.getUserByEmail(email));
  }

  @PostMapping("auth/signup")
  public String signUp(@Valid @RequestBody SignUpRequest signUpRequest) {
    return userService.signUp(signUpRequest);
  }

  @PutMapping("/updateUser")
  public ResponseEntity<User> updateUser(@Valid @RequestBody UpdateUserRequest updateRequest) {
    return ResponseEntity.ok().body(userService.updateUser(updateRequest));
  }

  @GetMapping("/findAllUsers")
  public List<UserSearchResponse> getAllUsers() {
    return userService.getAllUsers();
  }

  @PostMapping("auth/login")
  public ResponseEntity<String> login(
          @RequestBody LoginRequest loginRequest) {

    // In a real application, you would verify the password here
    return ResponseEntity.ok(userService.login(loginRequest));
  }

  @PutMapping("auth/changePassword")
  public ResponseEntity<String> changeMyPassword(
          @RequestBody ChangePasswordRequest changePasswordRequest) {
    return ResponseEntity.ok(userService.updatePassword(changePasswordRequest));
  }
}
