
package com.example.hrms.service;

import com.example.hrms.core.results.DataResult;
import com.example.hrms.core.results.Result;
import com.example.hrms.dto.JobAdvertisementDto;
import com.example.hrms.entities.JobAdvertisement;

import java.util.List;

public interface JobAdvertisementService {
    Result add(JobAdvertisement jobAdvertisement);
    DataResult<List<JobAdvertisementDto>> getAll();
    DataResult<List<JobAdvertisementDto>> getActive();
}
