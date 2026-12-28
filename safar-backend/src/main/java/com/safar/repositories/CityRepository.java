package com.safar.repositories;

import com.safar.entities.City;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CityRepository extends JpaRepository<City, Integer> {
    List<City> findByStateStateId(Integer stateId);
    boolean existsByNameAndStateStateId(String name, Integer stateId);
}