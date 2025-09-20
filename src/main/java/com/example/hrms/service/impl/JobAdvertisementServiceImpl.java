
package com.example.hrms.service.impl;

import com.example.hrms.core.results.DataResult;
import com.example.hrms.core.results.SuccessResult;
import com.example.hrms.dto.JobAdvertisementDto;
import com.example.hrms.entities.JobAdvertisement;
import com.example.hrms.repository.JobAdvertisementRepository;
import com.example.hrms.service.JobAdvertisementService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class JobAdvertisementServiceImpl implements JobAdvertisementService {

    private final JobAdvertisementRepository repo;

    public JobAdvertisementServiceImpl(JobAdvertisementRepository repo) {
        this.repo = repo;
    }

    @Override
    public com.example.hrms.core.results.Result add(JobAdvertisement jobAdvertisement) {
        repo.save(jobAdvertisement);
        return new SuccessResult("Job ad added");
    }

    @Override
    public DataResult<List<JobAdvertisementDto>> getAll() {
        List<JobAdvertisementDto> list = repo.findAll().stream().map(j -> new JobAdvertisementDto(
                j.getId(), j.getTitle(),
                j.getEmployer() != null ? j.getEmployer().getCompanyName() : null,
                j.getPosition() != null ? j.getPosition().getTitle() : null,
                j.getCity() != null ? j.getCity().getName() : null,
                j.isActive()
        )).collect(Collectors.toList());
        return new DataResult<>(list, true, "All job ads");
    }

    @Override
    public DataResult<List<JobAdvertisementDto>> getActive() {
        List<JobAdvertisementDto> list = repo.findByActiveTrue().stream().map(j -> new JobAdvertisementDto(
                j.getId(), j.getTitle(),
                j.getEmployer() != null ? j.getEmployer().getCompanyName() : null,
                j.getPosition() != null ? j.getPosition().getTitle() : null,
                j.getCity() != null ? j.getCity().getName() : null,
                j.isActive()
        )).collect(Collectors.toList());
        return new DataResult<>(list, true, "Active job ads");
    }
}
