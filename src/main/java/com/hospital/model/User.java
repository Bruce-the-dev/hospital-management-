package com.hospital.model;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@Data
@NoArgsConstructor
public class User {
private Integer userId;
private String userName;
private String FullName;
private String password;
private Role role;
private boolean status = true;
private LocalDateTime createdAt;
}
