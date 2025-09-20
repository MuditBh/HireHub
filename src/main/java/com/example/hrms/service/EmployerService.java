
package com.example.hrms.service;

import com.example.hrms.core.results.DataResult;
import com.example.hrms.core.results.Result;
import com.example.hrms.dto.EmployerDto;
import com.example.hrms.entities.Employer;

import java.util.List;

public interface EmployerService {
    Result register(Employer employer);
    DataResult<List<EmployerDto>> getAll();
}
