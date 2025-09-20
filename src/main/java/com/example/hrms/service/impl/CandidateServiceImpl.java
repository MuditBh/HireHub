
package com.example.hrms.service.impl;

import com.example.hrms.core.results.DataResult;
import com.example.hrms.core.results.ErrorResult;
import com.example.hrms.core.results.Result;
import com.example.hrms.core.results.SuccessResult;
import com.example.hrms.dto.CandidateDto;
import com.example.hrms.entities.Candidate;
import com.example.hrms.repository.CandidateRepository;
import com.example.hrms.service.CandidateService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CandidateServiceImpl implements CandidateService {

    private final CandidateRepository candidateRepository;

    public CandidateServiceImpl(CandidateRepository candidateRepository) {
        this.candidateRepository = candidateRepository;
    }

    @Override
    public Result register(Candidate candidate) {
        if(candidateRepository.existsByEmail(candidate.getEmail())) {
            return new ErrorResult("Email already exists");
        }
        candidateRepository.save(candidate);
        return new SuccessResult("Candidate registered");
    }

    @Override
    public DataResult<List<CandidateDto>> getAll() {
        return new DataResult<>(candidateRepository.findAll().stream()
                .map(c -> new CandidateDto(c.getId(), c.getName(), c.getLastName(), c.getEmail()))
                .collect(Collectors.toList()), true, "Candidates listed");
    }

    @Override
    public DataResult<CandidateDto> getById(Integer id) {
        return candidateRepository.findById(id)
                .map(c -> new DataResult<>(new CandidateDto(c.getId(), c.getName(), c.getLastName(), c.getEmail()), true, "Found"))
                .orElse(new DataResult<>(null, false, "Not found"));
    }
}
