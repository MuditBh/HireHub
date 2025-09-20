
package com.example.hrms.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "job_advertisements")
@Getter @Setter @NoArgsConstructor
public class JobAdvertisement {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotBlank
    private String title;

    private String description;

    @ManyToOne
    private Employer employer;

    @ManyToOne
    private JobPosition position;

    @ManyToOne
    private City city;

    private boolean active = true;
}
