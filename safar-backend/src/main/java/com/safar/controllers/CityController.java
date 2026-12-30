package com.safar.controllers;

import com.safar.entities.City;
import com.safar.services.CityService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/cities")
@CrossOrigin(origins = "http://localhost:5173")
public class CityController {

    private final CityService cityService;

    public CityController(CityService cityService) {
        this.cityService = cityService;
    }

    @GetMapping
    public List<City> getAllCities() {
        return cityService.getAllCities();
    }

    @GetMapping("/state/{stateId}")
    public List<City> getCitiesByState(@PathVariable Integer stateId) {
        return cityService.getCitiesByState(stateId);
    }

    @PostMapping
    public City createCity(@RequestBody Map<String, Object> body) {
        Integer stateId = (Integer) body.get("stateId");
        String name = (String) body.get("name");
        return cityService.createCity(stateId, name);
    }

    @DeleteMapping("/{id}")
    public void deleteCity(@PathVariable Integer id) {
        cityService.deleteCity(id);
    }
}