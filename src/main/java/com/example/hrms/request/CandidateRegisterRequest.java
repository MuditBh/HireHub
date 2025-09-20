
package com.example.hrms.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class CandidateRegisterRequest {
    @NotBlank private String name;
    @NotBlank private String lastName;
    @NotBlank @Size(min = 11, max = 11) private String nationalId;
    private Integer birthDate;
    @Email @NotBlank private String email;
    @NotBlank private String password;
    @NotBlank private String confirmPassword;
}
