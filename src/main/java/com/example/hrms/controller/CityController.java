
package com.example.hrms.controller;

import com.example.hrms.core.results.DataResult;
import com.example.hrms.core.results.Result;
import com.example.hrms.entities.City;
import com.example.hrms.service.CityService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cities")
public class CityController {
    private final CityService service;
    public CityController(CityService service) { this.service = service; }

    @PostMapping("/add")
    public Result add(@Valid @RequestBody City city) { return service.add(city); }

    @GetMapping("/getAll")
    public DataResult<List<City>> getAll() { return service.getAll(); }
}
