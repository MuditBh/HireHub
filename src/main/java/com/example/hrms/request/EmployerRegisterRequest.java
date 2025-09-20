
package com.example.hrms.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class EmployerRegisterRequest {
    @NotBlank private String companyName;
    private String companyWebPage;
    @Email @NotBlank private String email;
    private String phoneNumber;
    @NotBlank private String password;
    @NotBlank private String confirmPassword;
}
