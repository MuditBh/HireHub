
package com.example.hrms.request;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class JobApplicationRequest {
    @NotNull private Integer candidateId;
    @NotNull private Integer jobAdvertisementId;
}
