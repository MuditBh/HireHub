
package com.example.hrms.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter @AllArgsConstructor
public class JobAdvertisementDto {
    private Integer id;
    private String title;
    private String employerName;
    private String positionTitle;
    private String cityName;
    private boolean active;
}
