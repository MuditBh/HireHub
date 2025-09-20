
package com.example.hrms.service.impl;

import com.example.hrms.core.results.DataResult;
import com.example.hrms.core.results.SuccessResult;
import com.example.hrms.entities.City;
import com.example.hrms.repository.CityRepository;
import com.example.hrms.service.CityService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CityServiceImpl implements CityService {

    private final CityRepository cityRepository;

    public CityServiceImpl(CityRepository cityRepository) {
        this.cityRepository = cityRepository;
    }

    @Override
    public com.example.hrms.core.results.Result add(City city) {
        cityRepository.save(city);
        return new SuccessResult("City added");
    }

    @Override
    public DataResult<List<City>> getAll() {
        return new DataResult<>(cityRepository.findAll(), true, "Cities listed");
    }
}
