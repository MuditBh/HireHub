
package com.example.hrms.service.impl;

import com.example.hrms.core.results.DataResult;
import com.example.hrms.core.results.SuccessResult;
import com.example.hrms.entities.JobApplication;
import com.example.hrms.repository.JobApplicationRepository;
import com.example.hrms.service.JobApplicationService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JobApplicationServiceImpl implements JobApplicationService {

    private final JobApplicationRepository repo;

    public JobApplicationServiceImpl(JobApplicationRepository repo) { this.repo = repo; }

    @Override
    public com.example.hrms.core.results.Result apply(JobApplication application) {
        repo.save(application);
        return new SuccessResult("Applied successfully");
    }

    @Override
    public DataResult<List<JobApplication>> getAll() {
        return new DataResult<>(repo.findAll(), true, "Applications listed");
    }
}
