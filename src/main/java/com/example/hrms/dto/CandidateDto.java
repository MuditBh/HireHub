
package com.example.hrms.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter @AllArgsConstructor
public class CandidateDto {
    private Integer id;
    private String name;
    private String lastName;
    private String email;
}
