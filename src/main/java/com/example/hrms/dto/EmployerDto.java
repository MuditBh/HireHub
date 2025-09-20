
package com.example.hrms.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter @AllArgsConstructor
public class EmployerDto {
    private Integer id;
    private String companyName;
    private String email;
    private String phoneNumber;
}
