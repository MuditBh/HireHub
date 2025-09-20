
package com.example.hrms.service.impl;

import com.example.hrms.core.results.DataResult;
import com.example.hrms.core.results.SuccessResult;
import com.example.hrms.entities.JobPosition;
import com.example.hrms.repository.JobPositionRepository;
import com.example.hrms.service.JobPositionService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JobPositionServiceImpl implements JobPositionService {
    private final JobPositionRepository repo;
    public JobPositionServiceImpl(JobPositionRepository repo) { this.repo = repo; }

    @Override
    public com.example.hrms.core.results.Result add(JobPosition position) {
        repo.save(position);
        return new SuccessResult("Position added");
    }

    @Override
    public DataResult<List<JobPosition>> getAll() {
        return new DataResult<>(repo.findAll(), true, "Positions listed");
    }
}
