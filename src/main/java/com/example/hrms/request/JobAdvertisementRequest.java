
package com.example.hrms.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class JobAdvertisementRequest {
    @NotBlank private String title;
    private String description;
    @NotNull private Integer employerId;
    @NotNull private Integer positionId;
    @NotNull private Integer cityId;
}
