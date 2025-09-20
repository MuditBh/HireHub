
package com.example.hrms.repository;

import com.example.hrms.entities.Employer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployerRepository extends JpaRepository<Employer, Integer> {
    boolean existsByEmail(String email);
}
