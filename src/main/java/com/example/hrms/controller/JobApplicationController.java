
package com.example.hrms.controller;

import com.example.hrms.core.results.DataResult;
import com.example.hrms.core.results.Result;
import com.example.hrms.entities.JobApplication;
import com.example.hrms.entities.Candidate;
import com.example.hrms.entities.JobAdvertisement;
import com.example.hrms.request.JobApplicationRequest;
import com.example.hrms.service.JobApplicationService;
import com.example.hrms.repository.CandidateRepository;
import com.example.hrms.repository.JobAdvertisementRepository;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.List;

@RestController
@RequestMapping("/api/jobApplications")
public class JobApplicationController {

    private final JobApplicationService service;
    private final CandidateRepository candidateRepository;
    private final JobAdvertisementRepository jobAdvertisementRepository;

    public JobApplicationController(JobApplicationService service, CandidateRepository candidateRepository, JobAdvertisementRepository jobAdvertisementRepository) {
        this.service = service;
        this.candidateRepository = candidateRepository;
        this.jobAdvertisementRepository = jobAdvertisementRepository;
    }

    @PostMapping("/apply")
    public Result apply(@Valid @RequestBody JobApplicationRequest req) {
        JobApplication a = new JobApplication();
        candidateRepository.findById(req.getCandidateId()).ifPresent(a::setCandidate);
        jobAdvertisementRepository.findById(req.getJobAdvertisementId()).ifPresent(a::setJobAdvertisement);
        a.setAppliedAt(Instant.now().toString());
        return service.apply(a);
    }

    @GetMapping("/getAll")
    public DataResult<List<JobApplication>> getAll() { return service.getAll(); }
}
