
package com.example.hrms.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "employers")
@Getter @Setter @NoArgsConstructor
public class Employer {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotBlank
    private String companyName;

    private String companyWebPage;

    @Email @NotBlank
    private String email;

    private String phoneNumber;

    @NotBlank
    private String password;
}
