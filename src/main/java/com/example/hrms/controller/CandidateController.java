
package com.example.hrms.controller;

import com.example.hrms.core.results.DataResult;
import com.example.hrms.core.results.Result;
import com.example.hrms.dto.CandidateDto;
import com.example.hrms.entities.Candidate;
import com.example.hrms.request.CandidateRegisterRequest;
import com.example.hrms.service.CandidateService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/candidates")
public class CandidateController {

    private final CandidateService service;

    public CandidateController(CandidateService service) { this.service = service; }

    @PostMapping("/register")
    public Result register(@Valid @RequestBody CandidateRegisterRequest req) {
        Candidate c = new Candidate();
        c.setName(req.getName()); c.setLastName(req.getLastName());
        c.setNationalId(req.getNationalId()); c.setBirthDate(req.getBirthDate());
        c.setEmail(req.getEmail()); c.setPassword(req.getPassword());
        return service.register(c);
    }

    @GetMapping("/getAll")
    public DataResult<List<CandidateDto>> getAll() { return service.getAll(); }

    @GetMapping("/{id}")
    public DataResult<CandidateDto> getById(@PathVariable Integer id) { return service.getById(id); }
}
