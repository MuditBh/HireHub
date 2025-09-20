
package com.example.hrms.controller;

import com.example.hrms.core.results.DataResult;
import com.example.hrms.core.results.Result;
import com.example.hrms.entities.JobPosition;
import com.example.hrms.service.JobPositionService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/jobPositions")
public class JobPositionController {
    private final JobPositionService service;
    public JobPositionController(JobPositionService service) { this.service = service; }

    @PostMapping("/add")
    public Result add(@Valid @RequestBody JobPosition pos) { return service.add(pos); }

    @GetMapping("/getAll")
    public DataResult<List<JobPosition>> getAll() { return service.getAll(); }
}
