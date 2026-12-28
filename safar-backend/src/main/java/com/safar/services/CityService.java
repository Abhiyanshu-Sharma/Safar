package com.safar.services;

import com.safar.entities.City;
import com.safar.entities.State;
import com.safar.repositories.CityRepository;
import com.safar.repositories.StateRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CityService {

    private final CityRepository cityRepository;
    private final StateRepository stateRepository;

    public CityService(CityRepository cityRepository, StateRepository stateRepository) {
        this.cityRepository = cityRepository;
        this.stateRepository = stateRepository;
    }

    public List<City> getAllCities() {
        return cityRepository.findAll();
    }

    public List<City> getCitiesByState(Integer stateId) {
        return cityRepository.findByStateStateId(stateId);
    }

    public City createCity(Integer stateId, String name) {
        State state = stateRepository.findById(stateId)
                .orElseThrow(() -> new RuntimeException("State not found with id: " + stateId));

        if (cityRepository.existsByNameAndStateStateId(name, stateId)) {
            throw new RuntimeException("City already exists in this state: " + name);
        }

        City city = new City();
        city.setName(name);
        city.setState(state);
        return cityRepository.save(city);
    }

    public void deleteCity(Integer id) {
        cityRepository.deleteById(id);
    }
}