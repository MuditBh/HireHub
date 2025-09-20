
package com.example.hrms.service;

import com.example.hrms.core.results.DataResult;
import com.example.hrms.core.results.Result;
import com.example.hrms.dto.CandidateDto;
import com.example.hrms.entities.Candidate;

import java.util.List;

public interface CandidateService {
    Result register(Candidate candidate);
    DataResult<List<CandidateDto>> getAll();
    DataResult<CandidateDto> getById(Integer id);
}
