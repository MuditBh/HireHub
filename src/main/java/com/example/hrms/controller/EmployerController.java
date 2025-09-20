
package com.example.hrms.controller;

import com.example.hrms.core.results.DataResult;
import com.example.hrms.core.results.Result;
import com.example.hrms.dto.EmployerDto;
import com.example.hrms.entities.Employer;
import com.example.hrms.request.EmployerRegisterRequest;
import com.example.hrms.service.EmployerService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employers")
public class EmployerController {

    private final EmployerService service;
    public EmployerController(EmployerService service) { this.service = service; }

    @PostMapping("/register")
    public Result register(@Valid @RequestBody EmployerRegisterRequest req) {
        Employer e = new Employer();
        e.setCompanyName(req.getCompanyName()); e.setCompanyWebPage(req.getCompanyWebPage());
        e.setEmail(req.getEmail()); e.setPhoneNumber(req.getPhoneNumber());
        e.setPassword(req.getPassword());
        return service.register(e);
    }

    @GetMapping("/getAll")
    public DataResult<List<EmployerDto>> getAll() { return service.getAll(); }
}
