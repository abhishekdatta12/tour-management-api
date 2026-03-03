package com.abhishek.tour_management_api.mapper;

import com.abhishek.tour_management_api.dto.SignUpRequest;
import com.abhishek.tour_management_api.dto.UserSearchResponse;
import com.abhishek.tour_management_api.entity.User;
import java.util.List;
import java.util.stream.Collectors;

public class TourManagementMapper {

  public static List<UserSearchResponse> mapUsers(List<User> users) {
    return users.stream()
        .map(
            user -> {
              UserSearchResponse userSearchResponse = new UserSearchResponse();
              userSearchResponse.setEmail(user.getEmail());
              userSearchResponse.setFirstName(user.getFirstName());
              userSearchResponse.setLastName(user.getLastName());
              userSearchResponse.setGender(user.getGender());
              return userSearchResponse;
            })
        .collect(Collectors.toList());
  }

  public static User getUser(SignUpRequest signUpRequest) {
    User user = new User();
    user.setFirstName(signUpRequest.getFirstName());
    user.setLastName(signUpRequest.getLastName());
    user.setEmail(signUpRequest.getEmail());
    user.setGender(signUpRequest.getGender());
    user.setUsername(signUpRequest.getUserName());
    user.setPassword(signUpRequest.getPassword());
    return user;
  }
}
