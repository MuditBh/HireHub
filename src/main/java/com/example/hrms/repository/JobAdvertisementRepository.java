
package com.example.hrms.repository;

import com.example.hrms.entities.JobAdvertisement;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface JobAdvertisementRepository extends JpaRepository<JobAdvertisement, Integer> {
    List<JobAdvertisement> findByActiveTrue();
}
