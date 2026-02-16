package com.hospital.model.dto;

import com.hospital.model.Role;

import io.swagger.v3.oas.annotations.media.Schema;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
@Schema(
    description = "Input payload used to create or update a user"
)

public class userInput {    
    @NotBlank(message = "First name is required")
    @Schema(
        description = "User's user name",
        example = "John"
    )
private String userName;
@NotBlank(message = "Password must be included")
@Pattern(regexp = "^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*[!@#$%&*()-+=^])(?=\\\\S+$).{8,20}$\n",message = "password should contain at least 1 lowercase, 1 uppercase and a special character")
@Schema( description = "Password!123")
private String password;
    @Schema(
        description = "User's full names with space",
        example = "John Doe"
    )
    @NotBlank(message = "Full name is required")
    private String fullName;
    @Schema(description = "User's Role should be one of  three", example = "ADMIN,RECEPTIONIST or DOCTOR")
    @NotNull
    private Role role;
}
