package com.hospital.model.dto;

import com.hospital.model.Role;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Enumerated;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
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
        example = "Johhn"
    )
private String userName;
@NotBlank(message = "Password must be included")
@Schema( description = "User's password")
private String password;
    @Schema(
        description = "User's full names with space",
        example = "John Doe"
    )
    @NotBlank(message = "Full name is required")
    private String fullName;
    @Schema(description = "User's Role should be one of  three", example = "admin,receptionist or doctor")
    @NotNull
    private Role role;
}
