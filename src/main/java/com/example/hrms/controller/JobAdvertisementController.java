
package com.example.hrms.controller;

import com.example.hrms.core.results.DataResult;
import com.example.hrms.core.results.Result;
import com.example.hrms.dto.JobAdvertisementDto;
import com.example.hrms.entities.JobAdvertisement;
import com.example.hrms.request.JobAdvertisementRequest;
import com.example.hrms.service.CityService;
import com.example.hrms.service.EmployerService;
import com.example.hrms.service.JobAdvertisementService;
import com.example.hrms.service.JobPositionService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/jobAdvertisements")
public class JobAdvertisementController {

    private final JobAdvertisementService jobAdvertisementService;
    private final com.example.hrms.repository.EmployerRepository employerRepository;
    private final com.example.hrms.repository.JobPositionRepository positionRepository;
    private final com.example.hrms.repository.CityRepository cityRepository;

    public JobAdvertisementController(JobAdvertisementService jobAdvertisementService,
                                      com.example.hrms.repository.EmployerRepository employerRepository,
                                      com.example.hrms.repository.JobPositionRepository positionRepository,
                                      com.example.hrms.repository.CityRepository cityRepository) {
        this.jobAdvertisementService = jobAdvertisementService;
        this.employerRepository = employerRepository;
        this.positionRepository = positionRepository;
        this.cityRepository = cityRepository;
    }

    @PostMapping("/add")
    public Result add(@Valid @RequestBody JobAdvertisementRequest req) {
        JobAdvertisement j = new JobAdvertisement();
        j.setTitle(req.getTitle()); j.setDescription(req.getDescription());
        employerRepository.findById(req.getEmployerId()).ifPresent(j::setEmployer);
        positionRepository.findById(req.getPositionId()).ifPresent(j::setPosition);
        cityRepository.findById(req.getCityId()).ifPresent(j::setCity);
        return jobAdvertisementService.add(j);
    }

    @GetMapping("/getAll")
    public DataResult<List<JobAdvertisementDto>> getAll() { return jobAdvertisementService.getAll(); }

    @GetMapping("/getActive")
    public DataResult<List<JobAdvertisementDto>> getActive() { return jobAdvertisementService.getActive(); }
}
