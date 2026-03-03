package com.abhishek.tour_management_api.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "users")
@Data
public class User {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private long id;

  private String firstName;

  private String lastName;

  @Column(unique = true)
  private String email;

  private String gender;

  @Column(unique = true)
  private String phoneNumber;

  @Column(unique = true)
  private String username;

  private String password;
}
