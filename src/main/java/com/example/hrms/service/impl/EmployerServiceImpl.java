
package com.example.hrms.service.impl;

import com.example.hrms.core.results.DataResult;
import com.example.hrms.core.results.ErrorResult;
import com.example.hrms.core.results.Result;
import com.example.hrms.core.results.SuccessResult;
import com.example.hrms.dto.EmployerDto;
import com.example.hrms.entities.Employer;
import com.example.hrms.repository.EmployerRepository;
import com.example.hrms.service.EmployerService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class EmployerServiceImpl implements EmployerService {

    private final EmployerRepository employerRepository;

    public EmployerServiceImpl(EmployerRepository employerRepository) {
        this.employerRepository = employerRepository;
    }

    @Override
    public Result register(Employer employer) {
        if(employerRepository.existsByEmail(employer.getEmail())) {
            return new ErrorResult("Email already exists");
        }
        employerRepository.save(employer);
        return new SuccessResult("Employer registered");
    }

    @Override
    public DataResult<List<EmployerDto>> getAll() {
        return new DataResult<>(employerRepository.findAll().stream()
                .map(e -> new EmployerDto(e.getId(), e.getCompanyName(), e.getEmail(), e.getPhoneNumber()))
                .collect(Collectors.toList()), true, "Employers listed");
    }
}
