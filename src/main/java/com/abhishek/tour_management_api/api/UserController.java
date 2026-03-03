package com.abhishek.tour_management_api.api;

import com.abhishek.tour_management_api.dto.*;
import com.abhishek.tour_management_api.service.UserService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class UserController {

  @Autowired UserService userService;

  @GetMapping("getUserByEmail")
  @SecurityRequirement(name = "bearerAuth")
  public ResponseEntity<UserSearchResponse> getUserByEmail(String email) {
    return ResponseEntity.ok().body(userService.getUserByEmail(email));
  }

  @PostMapping("auth/signup")
  public String signUp(@Valid @RequestBody SignUpRequest signUpRequest) {
    return userService.signUp(signUpRequest);
  }

  @PutMapping("/updateUser")
  @SecurityRequirement(name = "bearerAuth")
  public ResponseEntity<UserSearchResponse> updateUser(
      @Valid @RequestBody UpdateUserRequest updateRequest) {
    return ResponseEntity.ok().body(userService.updateUser(updateRequest));
  }

  @GetMapping("/findAllUsers")
  @SecurityRequirement(name = "bearerAuth")
  public List<UserSearchResponse> getAllUsers() {
    return userService.getAllUsers();
  }

  @PostMapping("auth/login")
  public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest loginRequest) {

    // In a real application, you would verify the password here
    return ResponseEntity.ok(userService.login(loginRequest));
  }

  @PutMapping("auth/changePassword")
  @SecurityRequirement(name = "bearerAuth")
  public ResponseEntity<String> changeMyPassword(
      @RequestBody ChangePasswordRequest changePasswordRequest) {
    return ResponseEntity.ok(userService.updatePassword(changePasswordRequest));
  }
}
