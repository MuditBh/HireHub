
package com.example.hrms.service;

import com.example.hrms.core.results.DataResult;
import com.example.hrms.core.results.Result;
import com.example.hrms.entities.JobPosition;

import java.util.List;

public interface JobPositionService {
    Result add(JobPosition position);
    DataResult<List<JobPosition>> getAll();
}
