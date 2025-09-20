
package com.example.hrms.service;

import com.example.hrms.core.results.DataResult;
import com.example.hrms.core.results.Result;
import com.example.hrms.entities.JobApplication;

import java.util.List;

public interface JobApplicationService {
    Result apply(JobApplication application);
    DataResult<List<JobApplication>> getAll();
}
